package com.autodailyboard.ui.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity
import com.autodailyboard.domain.model.MaintenanceAlert
import com.autodailyboard.domain.model.MaintenanceStatus
import com.autodailyboard.ui.viewmodel.MainViewModel
import com.autodailyboard.util.toBrazilianDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AutoDailyBoardAppScreen(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val cars by viewModel.cars.collectAsState(initial = emptyList())
    val alerts by viewModel.alerts.collectAsState(initial = emptyList())
    val preferences by viewModel.preferences.collectAsState(initial = viewModel.preferences.value)
    val message by viewModel.message.collectAsState(initial = null)
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(message) {
        message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState) }) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {
                HomeTabs(
                    dashboardContent = {
                        DashboardScreen(
                            alerts = alerts,
                            alertAdvanceKm = preferences.alertAdvanceKm,
                            alertAdvanceDays = preferences.alertAdvanceDays,
                            pendingOnly = preferences.showOnlyPendingAlerts,
                            onSavePreferences = viewModel::updatePreferences
                        )
                    },
                    carsContent = {
                        CarsScreen(
                            cars = cars,
                            onAddCar = viewModel::addCar,
                            onUpdateCar = viewModel::updateCar,
                            onDeleteCar = viewModel::deleteCar,
                            onOpenCar = { carId -> navController.navigate("car/$carId") }
                        )
                    }
                )
            }

            composable(
                route = "car/{carId}",
                arguments = listOf(navArgument("carId") { type = NavType.LongType })
            ) { backStackEntry ->
                val carId = backStackEntry.arguments?.getLong("carId") ?: return@composable
                val car by viewModel.observeCar(carId).collectAsState(initial = null)
                val parts by viewModel.observeParts(carId).collectAsState(initial = emptyList())
                val services by viewModel.observeServices(carId).collectAsState(initial = emptyList())
                val carAlerts = alerts.filter { it.carId == carId }

                car?.let {
                    CarDetailScreen(
                        car = it,
                        parts = parts,
                        services = services,
                        alerts = carAlerts,
                        onBack = { navController.popBackStack() },
                        onAddPart = { name, category, brand, kmInterval, monthsInterval, installedKm ->
                            viewModel.addPart(carId, name, category, brand, kmInterval, monthsInterval, installedKm)
                        },
                        onUpdatePart = viewModel::updatePart,
                        onDeletePart = viewModel::deletePart,
                        onAddService = { partIdText, serviceType, notes, odometerKm, cost ->
                            viewModel.addService(
                                carId = carId,
                                partId = partIdText.toLongOrNull(),
                                serviceType = serviceType,
                                notes = notes,
                                odometerKm = odometerKm,
                                cost = cost
                            )
                        },
                        onUpdateService = { existing, partIdText, serviceType, notes, odometerKm, cost ->
                            viewModel.updateService(
                                existing = existing,
                                partId = partIdText.toLongOrNull(),
                                serviceType = serviceType,
                                notes = notes,
                                odometerKm = odometerKm,
                                cost = cost
                            )
                        },
                        onDeleteService = viewModel::deleteService
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeTabs(
    dashboardContent: @Composable () -> Unit,
    carsContent: @Composable () -> Unit
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF0B3954), Color(0xFF087E8B))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            Column {
                Text("Diario de Bordo", color = Color.White, style = MaterialTheme.typography.headlineSmall)
                Text("Manutencao Automotiva", color = Color(0xFFEAF7FF))
            }
        }

        TabRow(selectedTabIndex = selectedTab) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Dashboard") })
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Carros") })
        }

        if (selectedTab == 0) dashboardContent() else carsContent()
    }
}

@Composable
private fun DashboardScreen(
    alerts: List<MaintenanceAlert>,
    alertAdvanceKm: Int,
    alertAdvanceDays: Int,
    pendingOnly: Boolean,
    onSavePreferences: (String, String, Boolean) -> Unit
) {
    var km by rememberSaveable(alertAdvanceKm) { mutableStateOf(alertAdvanceKm.toString()) }
    var days by rememberSaveable(alertAdvanceDays) { mutableStateOf(alertAdvanceDays.toString()) }
    var onlyPending by rememberSaveable(pendingOnly) { mutableStateOf(pendingOnly) }

    val filtered = if (onlyPending) alerts.filter { it.status != MaintenanceStatus.ON_TIME } else alerts

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(
                colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFE9F5F7)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Preferencias de alerta", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = km,
                        onValueChange = { km = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Antecedencia por km") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    OutlinedTextField(
                        value = days,
                        onValueChange = { days = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Antecedencia por dias") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = onlyPending, onCheckedChange = { onlyPending = it })
                        Text("Mostrar somente pendentes")
                    }
                    Button(onClick = { onSavePreferences(km, days, onlyPending) }) {
                        Text("Salvar")
                    }
                }
            }
        }

        item {
            Text("Alertas", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        if (filtered.isEmpty()) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text("Nenhum alerta ativo.", modifier = Modifier.padding(12.dp))
                }
            }
        }

        items(filtered, key = { it.partId }) { alert ->
            val bg = when (alert.status) {
                MaintenanceStatus.OVERDUE -> Color(0xFFFFE5E5)
                MaintenanceStatus.DUE_SOON -> Color(0xFFFFF3D8)
                MaintenanceStatus.ON_TIME -> Color(0xFFE6F4EA)
            }
            val statusText = when (alert.status) {
                MaintenanceStatus.OVERDUE -> "Atrasada"
                MaintenanceStatus.DUE_SOON -> "Proxima"
                MaintenanceStatus.ON_TIME -> "Em dia"
            }

            Card(colors = CardDefaults.cardColors(containerColor = bg), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${alert.carName} - ${alert.partName}", fontWeight = FontWeight.Bold)
                    Text("Status: $statusText")
                    Text("Km restantes: ${alert.kmRemaining ?: "-"}")
                    Text("Dias restantes: ${alert.daysRemaining ?: "-"}")
                }
            }
        }
    }
}

@Composable
private fun CarsScreen(
    cars: List<CarEntity>,
    onAddCar: (String, String, String, String, String, String) -> Unit,
    onUpdateCar: (CarEntity, String, String, String, String, String, String) -> Unit,
    onDeleteCar: (CarEntity) -> Unit,
    onOpenCar: (Long) -> Unit
) {
    var showCarForm by rememberSaveable { mutableStateOf(false) }
    val arrowRotation by animateFloatAsState(
        targetValue = if (showCarForm) 180f else 0f,
        animationSpec = tween(durationMillis = 220),
        label = "carFormArrowRotation"
    )
    var nickname by rememberSaveable { mutableStateOf("") }
    var brand by rememberSaveable { mutableStateOf("") }
    var model by rememberSaveable { mutableStateOf("") }
    var plate by rememberSaveable { mutableStateOf("") }
    var year by rememberSaveable { mutableStateOf("") }
    var currentKm by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFF4F7FB))
            ) {
                Column(
                    modifier = Modifier
                        .padding(12.dp)
                        .animateContentSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showCarForm = !showCarForm },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Novo carro", fontWeight = FontWeight.Bold)
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = if (showCarForm) "Recolher formulario" else "Expandir formulario",
                            modifier = Modifier.rotate(arrowRotation)
                        )
                    }

                    if (showCarForm) {
                        OutlinedTextField(value = nickname, onValueChange = { nickname = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Apelido") })
                        OutlinedTextField(value = brand, onValueChange = { brand = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Marca") })
                        OutlinedTextField(value = model, onValueChange = { model = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Modelo") })
                        OutlinedTextField(value = plate, onValueChange = { plate = it.uppercase() }, modifier = Modifier.fillMaxWidth(), label = { Text("Placa") })
                        OutlinedTextField(value = year, onValueChange = { year = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Ano") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                        OutlinedTextField(value = currentKm, onValueChange = { currentKm = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM atual") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                        Button(onClick = {
                            onAddCar(nickname, brand, model, plate, year, currentKm)
                            nickname = ""
                            brand = ""
                            model = ""
                            plate = ""
                            year = ""
                            currentKm = ""
                            showCarForm = false
                        }) { Text("Salvar carro") }
                    }
                }
            }
        }

        items(cars, key = { it.id }) { car ->
            CarCard(
                car = car,
                onUpdateCar = onUpdateCar,
                onDeleteCar = onDeleteCar,
                onOpenCar = onOpenCar
            )
        }
    }
}

@Composable
private fun CarCard(
    car: CarEntity,
    onUpdateCar: (CarEntity, String, String, String, String, String, String) -> Unit,
    onDeleteCar: (CarEntity) -> Unit,
    onOpenCar: (Long) -> Unit
) {
    var editing by rememberSaveable(car.id) { mutableStateOf(false) }
    var nickname by rememberSaveable(car.id, car.nickname) { mutableStateOf(car.nickname) }
    var brand by rememberSaveable(car.id, car.brand) { mutableStateOf(car.brand) }
    var model by rememberSaveable(car.id, car.model) { mutableStateOf(car.model) }
    var plate by rememberSaveable(car.id, car.plate) { mutableStateOf(car.plate) }
    var year by rememberSaveable(car.id, car.year) { mutableStateOf(car.year.toString()) }
    var km by rememberSaveable(car.id, car.currentKm) { mutableStateOf(car.currentKm.toString()) }

    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("${car.nickname} - ${car.brand} ${car.model}", fontWeight = FontWeight.Bold)
            Text("Placa ${car.plate} | Ano ${car.year} | KM ${car.currentKm}")

            if (editing) {
                OutlinedTextField(value = nickname, onValueChange = { nickname = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Apelido") })
                OutlinedTextField(value = brand, onValueChange = { brand = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Marca") })
                OutlinedTextField(value = model, onValueChange = { model = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Modelo") })
                OutlinedTextField(value = plate, onValueChange = { plate = it.uppercase() }, modifier = Modifier.fillMaxWidth(), label = { Text("Placa") })
                OutlinedTextField(value = year, onValueChange = { year = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Ano") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                OutlinedTextField(value = km, onValueChange = { km = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { onOpenCar(car.id) }) { Text("Detalhes") }
                TextButton(onClick = { editing = !editing }) { Text(if (editing) "Cancelar" else "Editar") }
                if (editing) {
                    TextButton(onClick = {
                        onUpdateCar(car, nickname, brand, model, plate, year, km)
                        editing = false
                    }) { Text("Salvar") }
                }
                TextButton(onClick = { onDeleteCar(car) }) { Text("Excluir") }
            }
        }
    }
}

@Composable
private fun CarDetailScreen(
    car: CarEntity,
    parts: List<PartEntity>,
    services: List<ServiceEntity>,
    alerts: List<MaintenanceAlert>,
    onBack: () -> Unit,
    onAddPart: (String, String, String, String, String, String) -> Unit,
    onUpdatePart: (PartEntity, String, String, String, String, String, String) -> Unit,
    onDeletePart: (PartEntity) -> Unit,
    onAddService: (String, String, String, String, String) -> Unit,
    onUpdateService: (ServiceEntity, String, String, String, String, String) -> Unit,
    onDeleteService: (ServiceEntity) -> Unit
) {
    var showPartForm by rememberSaveable { mutableStateOf(false) }
    var showServiceForm by rememberSaveable { mutableStateOf(false) }
    var showAlerts by rememberSaveable { mutableStateOf(false) }
    var showPartsList by rememberSaveable { mutableStateOf(false) }
    var showServicesList by rememberSaveable { mutableStateOf(false) }

    var partName by rememberSaveable { mutableStateOf("") }
    var partCategory by rememberSaveable { mutableStateOf("") }
    var partBrand by rememberSaveable { mutableStateOf("") }
    var partKmInterval by rememberSaveable { mutableStateOf("") }
    var partMonthsInterval by rememberSaveable { mutableStateOf("") }
    var installedKm by rememberSaveable { mutableStateOf("") }

    var servicePartId by rememberSaveable { mutableStateOf("") }
    var serviceType by rememberSaveable { mutableStateOf("") }
    var serviceNotes by rememberSaveable { mutableStateOf("") }
    var serviceKm by rememberSaveable { mutableStateOf("") }
    var serviceCost by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Voltar") }

        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(car.nickname, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("${car.brand} ${car.model} | ${car.plate}")
                Text("Ano ${car.year} | Quilometragem ${car.currentKm} km")
            }
        }

        CollapsibleSectionCard(
            title = "Cadastrar peça",
            expanded = showPartForm,
            onToggle = { showPartForm = !showPartForm }
        ) {
            OutlinedTextField(value = partName, onValueChange = { partName = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Nome") })
            OutlinedTextField(value = partCategory, onValueChange = { partCategory = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Categoria") })
            OutlinedTextField(value = partBrand, onValueChange = { partBrand = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Marca") })
            OutlinedTextField(value = partKmInterval, onValueChange = { partKmInterval = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Intervalo km (opcional)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = partMonthsInterval, onValueChange = { partMonthsInterval = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Intervalo meses (opcional)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = installedKm, onValueChange = { installedKm = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM instalacao") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            Button(onClick = {
                onAddPart(partName, partCategory, partBrand, partKmInterval, partMonthsInterval, installedKm)
                partName = ""
                partCategory = ""
                partBrand = ""
                partKmInterval = ""
                partMonthsInterval = ""
                installedKm = ""
                showPartForm = false
            }) { Text("Salvar peça") }
        }

        CollapsibleSectionCard(
            title = "Registrar servico",
            expanded = showServiceForm,
            onToggle = { showServiceForm = !showServiceForm }
        ) {
            OutlinedTextField(value = servicePartId, onValueChange = { servicePartId = it }, modifier = Modifier.fillMaxWidth(), label = { Text("ID da peça (opcional)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = serviceType, onValueChange = { serviceType = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Tipo de servico") })
            OutlinedTextField(value = serviceNotes, onValueChange = { serviceNotes = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Observacoes") })
            OutlinedTextField(value = serviceKm, onValueChange = { serviceKm = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM do servico") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = serviceCost, onValueChange = { serviceCost = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Custo (opcional)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
            Button(onClick = {
                onAddService(servicePartId, serviceType, serviceNotes, serviceKm, serviceCost)
                servicePartId = ""
                serviceType = ""
                serviceNotes = ""
                serviceKm = ""
                serviceCost = ""
                showServiceForm = false
            }) { Text("Salvar servico") }
        }

        CollapsibleSectionCard(
            title = "Alertas do carro",
            expanded = showAlerts,
            onToggle = { showAlerts = !showAlerts }
        ) {
            if (alerts.isEmpty()) {
                Text("Sem alertas no momento.")
            } else {
                alerts.forEach { alert ->
                    val status = when (alert.status) {
                        MaintenanceStatus.ON_TIME -> "Em dia"
                        MaintenanceStatus.DUE_SOON -> "Proxima"
                        MaintenanceStatus.OVERDUE -> "Atrasada"
                    }
                    Text("$status - ${alert.partName}")
                }
            }
        }

        CollapsibleSectionCard(
            title = "Peças cadastradas",
            expanded = showPartsList,
            onToggle = { showPartsList = !showPartsList }
        ) {
            if (parts.isEmpty()) {
                Text("Nenhuma peça cadastrada.")
            } else {
                parts.forEach { part ->
                    PartRow(part = part, onUpdatePart = onUpdatePart, onDeletePart = onDeletePart)
                    HorizontalDivider()
                }
            }
        }

        CollapsibleSectionCard(
            title = "Historico de servicos",
            expanded = showServicesList,
            onToggle = { showServicesList = !showServicesList }
        ) {
            if (services.isEmpty()) {
                Text("Nenhum servico registrado.")
            } else {
                services.forEach { service ->
                    ServiceRow(service = service, onUpdateService = onUpdateService, onDeleteService = onDeleteService)
                    HorizontalDivider()
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun CollapsibleSectionCard(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val arrowRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 220),
        label = "detailSectionArrow"
    )

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .animateContentSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontWeight = FontWeight.Bold)
                Icon(
                    imageVector = Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (expanded) "Recolher secao" else "Expandir secao",
                    modifier = Modifier.rotate(arrowRotation)
                )
            }

            if (expanded) {
                content()
            }
        }
    }
}

@Composable
private fun PartRow(
    part: PartEntity,
    onUpdatePart: (PartEntity, String, String, String, String, String, String) -> Unit,
    onDeletePart: (PartEntity) -> Unit
) {
    var editing by rememberSaveable(part.id) { mutableStateOf(false) }
    var name by rememberSaveable(part.id, part.name) { mutableStateOf(part.name) }
    var category by rememberSaveable(part.id, part.category) { mutableStateOf(part.category) }
    var brand by rememberSaveable(part.id, part.brand) { mutableStateOf(part.brand) }
    var kmInterval by rememberSaveable(part.id, part.replacementEveryKm) { mutableStateOf(part.replacementEveryKm?.toString() ?: "") }
    var monthsInterval by rememberSaveable(part.id, part.replacementEveryMonths) { mutableStateOf(part.replacementEveryMonths?.toString() ?: "") }
    var installedKm by rememberSaveable(part.id, part.installedAtKm) { mutableStateOf(part.installedAtKm.toString()) }

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("#${part.id} ${part.name} (${part.category})")
        Text("Marca ${part.brand} | Instalacao ${part.installedAtKm} km")

        if (editing) {
            OutlinedTextField(value = name, onValueChange = { name = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Nome") })
            OutlinedTextField(value = category, onValueChange = { category = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Categoria") })
            OutlinedTextField(value = brand, onValueChange = { brand = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Marca") })
            OutlinedTextField(value = kmInterval, onValueChange = { kmInterval = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Intervalo km") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = monthsInterval, onValueChange = { monthsInterval = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Intervalo meses") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = installedKm, onValueChange = { installedKm = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM instalacao") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = { editing = !editing }) { Text(if (editing) "Cancelar" else "Editar") }
            if (editing) {
                TextButton(onClick = {
                    onUpdatePart(part, name, category, brand, kmInterval, monthsInterval, installedKm)
                    editing = false
                }) { Text("Salvar") }
            }
            TextButton(onClick = { onDeletePart(part) }) { Text("Excluir") }
        }
    }
}

@Composable
private fun ServiceRow(
    service: ServiceEntity,
    onUpdateService: (ServiceEntity, String, String, String, String, String) -> Unit,
    onDeleteService: (ServiceEntity) -> Unit
) {
    var editing by rememberSaveable(service.id) { mutableStateOf(false) }
    var partId by rememberSaveable(service.id, service.partId) { mutableStateOf(service.partId?.toString() ?: "") }
    var type by rememberSaveable(service.id, service.serviceType) { mutableStateOf(service.serviceType) }
    var notes by rememberSaveable(service.id, service.notes) { mutableStateOf(service.notes) }
    var km by rememberSaveable(service.id, service.odometerKm) { mutableStateOf(service.odometerKm.toString()) }
    var cost by rememberSaveable(service.id, service.cost) { mutableStateOf(service.cost?.toString() ?: "") }

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("#${service.id} ${service.serviceType}")
        Text("${service.odometerKm} km em ${service.serviceDate.toBrazilianDate()}")

        if (editing) {
            OutlinedTextField(value = partId, onValueChange = { partId = it }, modifier = Modifier.fillMaxWidth(), label = { Text("ID peça") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = type, onValueChange = { type = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Tipo") })
            OutlinedTextField(value = notes, onValueChange = { notes = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Observacoes") })
            OutlinedTextField(value = km, onValueChange = { km = it }, modifier = Modifier.fillMaxWidth(), label = { Text("KM") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = cost, onValueChange = { cost = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Custo") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = { editing = !editing }) { Text(if (editing) "Cancelar" else "Editar") }
            if (editing) {
                TextButton(onClick = {
                    onUpdateService(service, partId, type, notes, km, cost)
                    editing = false
                }) { Text("Salvar") }
            }
            TextButton(onClick = { onDeleteService(service) }) { Text("Excluir") }
        }
    }
}
