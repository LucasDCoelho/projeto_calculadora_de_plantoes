package rabbitlabs.com.br.calculadoradeplantoes.presentation.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.datetime.LocalDate
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDayType
import rabbitlabs.com.br.calculadoradeplantoes.presentation.theme.ShiftColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(viewModel: CalendarViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedDay by remember { mutableStateOf<WorkDay?>(null) }
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Minha Escala",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                    )
                },
                actions = {
                    IconButton(onClick = { /* Configurações */ }) {
                        Icon(Icons.Default.Settings, contentDescription = "Configurações")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = ShiftColors.Background,
                    titleContentColor = ShiftColors.OnBackground
                )
            )
        },
        containerColor = ShiftColors.Background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            // Cabeçalho dos dias da semana
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                val diasSemana = listOf("Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb")
                diasSemana.forEach { dia ->
                    Text(
                        text = dia,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = ShiftColors.OnBackground.copy(alpha = 0.6f)
                        )
                    )
                }
            }

            // Grade do Calendário
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.days) { day ->
                    ItemDiaEscala(
                        day = day,
                        onClick = {
                            selectedDay = day
                            showBottomSheet = true
                        }
                    )
                }
            }
        }

        if (showBottomSheet && selectedDay != null) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState,
                containerColor = ShiftColors.Surface,
                contentColor = ShiftColors.OnSurface
            ) {
                ShiftBottomSheetContent(
                    date = selectedDay!!.date,
                    onAction = { 
                        showBottomSheet = false
                    }
                )
            }
        }
    }
}

@Composable
fun ItemDiaEscala(day: WorkDay, onClick: () -> Unit) {
    val backgroundColor = when (day.type) {
        WorkDayType.WORK -> ShiftColors.Trabalho
        WorkDayType.REST -> ShiftColors.Folga
        WorkDayType.SWAP_IN -> ShiftColors.Troca
        WorkDayType.SWAP_OUT -> ShiftColors.Troca.copy(alpha = 0.5f)
        else -> Color.Transparent
    }

    val contentColor = if (day.type == WorkDayType.WORK) ShiftColors.TextoTrabalho else ShiftColors.OnSurface

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .minimumInteractiveComponentSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = day.date.dayOfMonth.toString(),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            )
            Text(
                text = getDiaSemanaAbreviado(day.date),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    color = contentColor.copy(alpha = 0.8f)
                )
            )
        }
    }
}

@Composable
fun ShiftBottomSheetContent(date: LocalDate, onAction: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${date.dayOfMonth}/${date.monthNumber}/${date.year}",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        BottomSheetButton(
            text = "Adicionar Hora Extra",
            icon = Icons.Default.Add,
            onClick = { onAction("EXTRA") }
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        BottomSheetButton(
            text = "Registrar Troca",
            icon = Icons.Default.Refresh,
            onClick = { onAction("SWAP") }
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        BottomSheetButton(
            text = "Registrar Falta",
            icon = Icons.Default.Close,
            onClick = { onAction("MISS") },
            color = MaterialTheme.colorScheme.error
        )
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun BottomSheetButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    color: Color = MaterialTheme.colorScheme.primary
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Icon(icon, contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
    }
}

private fun getDiaSemanaAbreviado(date: LocalDate): String {
    return when(date.dayOfWeek.name) {
        "MONDAY" -> "Seg"
        "TUESDAY" -> "Ter"
        "WEDNESDAY" -> "Qua"
        "THURSDAY" -> "Qui"
        "FRIDAY" -> "Sex"
        "SATURDAY" -> "Sáb"
        "SUNDAY" -> "Dom"
        else -> ""
    }
}
