import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CyberSecurityApp()
        }
    }
}

@Composable
fun CyberSecurityApp() {
    var currentScreen by remember { mutableStateOf("home") }

    when (currentScreen) {
        "home" -> HomeScreen { screen -> currentScreen = screen }
        "report" -> ReportIncidentScreen { currentScreen = "home" }
        "contact" -> ContactSupportScreen { currentScreen = "home" }
        "alerts" -> AlertsScreen { currentScreen = "home" }
        "resources" -> ResourcesScreen { currentScreen = "home" }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Stay Safe from Cyber Threats",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF1976D2)
                        )
                    )
                }
            ) { paddingValues ->
                LandingPageContent(
                    modifier = Modifier.padding(paddingValues),
                    onNavigate = onNavigate
                )
            }
        }
    }
}

@Composable
fun LandingPageContent(modifier: Modifier = Modifier, onNavigate: (String) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HeaderSection()

        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )

        // Direct action items without separate function
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickActionItem(
                title = "Report Incident",
                initialChecked = false,
                color = Color(0xFFF44336),
                onClick = { onNavigate("report") }
            )
            QuickActionItem(
                title = "Alerts",
                initialChecked = false,
                color = Color(0xFF4CAF50),
                onClick = { onNavigate("alerts") }
            )
            QuickActionItem(
                title = "Resources",
                initialChecked = false,
                color = Color(0xFF2196F3),
                onClick = { onNavigate("resources") }
            )
            QuickActionItem(
                title = "Contact Support",
                initialChecked = false,
                color = Color(0xFF9C27B0),
                onClick = { onNavigate("contact") }
            )
        }

        SecurityTipsSection()
        EmergencyContactSection()
    }
}

@Composable
fun QuickActionItem(
    title: String,
    initialChecked: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    val checkedState = remember { mutableStateOf(initialChecked) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                checkedState.value = !checkedState.value
                onClick()
            },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    // Empty content
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF333333)
                )
            }
            Checkbox(
                checked = checkedState.value,
                onCheckedChange = { checkedState.value = it }
            )
        }
    }
}

@Composable
fun HeaderSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1976D2)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                // Empty content
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Cybersecurity Protection",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Stay protected against online threats",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun SecurityTipsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Security Tips",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Spacer(modifier = Modifier.height(12.dp))
            SecurityTip("Use strong, unique passwords")
            SecurityTip("Enable two-factor authentication")
            SecurityTip("Keep software updated")
            SecurityTip("Be cautious with email attachments")
            SecurityTip("Regularly backup your data")
        }
    }
}

@Composable
fun SecurityTip(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFF4CAF50))
        ) {
            // Empty content
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF666666)
        )
    }
}

@Composable
fun EmergencyContactSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Emergency Contacts",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD32F2F)
            )
            Spacer(modifier = Modifier.height(12.dp))
            ContactItem("Cyber Crime Helpline", "1800-123-456")
            ContactItem("IT Department", "1800-789-012")
            ContactItem("Local Police", "100")
        }
    }
}

@Composable
fun ContactItem(service: String, number: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFF1976D2))
            ) {
                // Empty content
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = service,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF333333)
            )
        }
        Text(
            text = number,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF1976D2),
            fontWeight = FontWeight.Bold
        )
    }
}

// RESOURCES SCREEN
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResourcesScreen(onBack: () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Cybersecurity Resources",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF1976D2)
                        ),
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        }
                    )
                }
            ) { paddingValues ->
                ResourcesContent(modifier = Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun ResourcesContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Educational Resources",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Learn how to protect yourself online",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Quick Tips Section
        Text(
            text = "Essential Cybersecurity Tips",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )

        ResourceCard(
            title = "Password Security",
            color = Color(0xFF2196F3),
            description = "Learn how to create and manage strong passwords",
            content = arrayOf(
                "Use at least 12 characters with mix of letters, numbers, and symbols",
                "Never reuse passwords across different accounts",
                "Use a password manager to store your passwords securely",
                "Enable two-factor authentication whenever possible",
                "Change passwords immediately after a data breach"
            )
        )

        ResourceCard(
            title = "Phishing Protection",
            color = Color(0xFFFF9800),
            description = "Identify and avoid phishing attempts",
            content = arrayOf(
                "Check sender email addresses carefully",
                "Look for spelling and grammar mistakes",
                "Never click suspicious links in emails or messages",
                "Verify requests for personal information",
                "Hover over links to see actual URLs before clicking"
            )
        )

        ResourceCard(
            title = "Social Media Safety",
            color = Color(0xFF4CAF50),
            description = "Protect your privacy on social platforms",
            content = arrayOf(
                "Review and adjust privacy settings regularly",
                "Be careful about sharing personal information",
                "Think before you post - content can be permanent",
                "Be cautious of friend requests from strangers",
                "Use different passwords for social media accounts"
            )
        )

        // Books & Guides Section
        Text(
            text = "Recommended Books & Guides",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        BookResourceCard(
            title = "The Art of Invisibility",
            author = "Kevin Mitnick",
            description = "Learn how to protect your privacy and identity in the digital world",
            level = "Beginner to Advanced",
            topics = arrayOf("Privacy", "Anonymity", "Digital Footprint")
        )

        BookResourceCard(
            title = "Cybersecurity for Beginners",
            author = "Raef Meeuwisse",
            description = "Essential guide to understanding and implementing cybersecurity basics",
            level = "Beginner",
            topics = arrayOf("Fundamentals", "Threats", "Protection")
        )

        BookResourceCard(
            title = "Social Engineering: The Science of Human Hacking",
            author = "Christopher Hadnagy",
            description = "Understand how attackers manipulate people and how to protect yourself",
            level = "Intermediate",
            topics = arrayOf("Psychology", "Manipulation", "Defense")
        )

        // Online Resources Section
        Text(
            text = "Online Learning Platforms",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        OnlineResourceCard(
            title = "Cybersecurity & Infrastructure Security Agency (CISA)",
            website = "www.cisa.gov",
            description = "Free cybersecurity resources and alerts from the US government",
            type = "Government Resource",
            features = arrayOf("Alerts", "Guidance", "Tools", "Training")
        )

        OnlineResourceCard(
            title = "Stay Safe Online",
            website = "www.staysafeonline.org",
            description = "NCSA's resource for cybersecurity awareness and education",
            type = "Non-Profit",
            features = arrayOf("Tips", "Webinars", "Resources", "Community")
        )

        OnlineResourceCard(
            title = "Google Security Center",
            website = "safety.google",
            description = "Google's comprehensive security and privacy resources",
            type = "Corporate",
            features = arrayOf("Privacy Tools", "Security Checkup", "Family Safety")
        )

        // Local Malawi Resources
        Text(
            text = "Local Resources - Malawi",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        LocalResourceCard(
            organization = "MACRA Cybersecurity Guidelines",
            contact = "www.macra.org.mw/cybersecurity",
            description = "Official cybersecurity guidelines and resources for Malawi",
            services = arrayOf("Guidelines", "Regulations", "Awareness", "Support")
        )

        LocalResourceCard(
            organization = "Malawi Police Cyber Crime Unit",
            contact = "cybercrime@police.gov.mw",
            description = "Specialized unit for cyber crime investigation and prevention",
            services = arrayOf("Reporting", "Investigation", "Prevention", "Education")
        )

        // Important Notice
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E8)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Continuous Learning",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "• Cybersecurity threats evolve constantly - stay updated\n" +
                            "• Practice what you learn in your daily online activities\n" +
                            "• Share knowledge with family and friends\n" +
                            "• Report new threats to relevant authorities\n" +
                            "• Regular training is key to staying protected",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF666666),
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun ResourceCard(
    title: String,
    color: Color,
    description: String,
    content: Array<String>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header with colored accent
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Description
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Content items
            Column {
                for (item in content) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "• ",
                            style = MaterialTheme.typography.bodySmall,
                            color = color,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF666666),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BookResourceCard(
    title: String,
    author: String,
    description: String,
    level: String,
    topics: Array<String>
) {
    // Helper function inside composable
    fun buildTopicsString(topics: Array<String>): String {
        val result = StringBuilder()
        var i = 0
        while (i < topics.size) {
            result.append(topics[i])
            if (i < topics.size - 1) {
                result.append(" • ")
            }
            i++
        }
        return result.toString()
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            // Colored accent instead of icon
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF795548))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Text(
                    text = "by $author",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF666666),
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF666666),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                // Level and topics - FIXED: Using manual string building
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFE3F2FD))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = level,
                            color = Color(0xFF1976D2),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    // Manual string building for topics
                    Text(
                        text = buildTopicsString(topics),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF888888),
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun OnlineResourceCard(
    title: String,
    website: String,
    description: String,
    type: String,
    features: Array<String>
) {
    // Helper function inside composable
    fun buildFeaturesString(features: Array<String>): String {
        val result = StringBuilder()
        var i = 0
        while (i < features.size) {
            result.append(features[i])
            if (i < features.size - 1) {
                result.append(" • ")
            }
            i++
        }
        return result.toString()
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Text(
                text = website,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF1976D2),
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFE8F5E8))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = type,
                        color = Color(0xFF2E7D32),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                // Manual string building for features
                Text(
                    text = buildFeaturesString(features),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF888888),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun LocalResourceCard(
    organization: String,
    contact: String,
    description: String,
    services: Array<String>
) {
    // Helper function inside composable
    fun buildServicesString(services: Array<String>): String {
        val result = StringBuilder()
        var i = 0
        while (i < services.size) {
            result.append(services[i])
            if (i < services.size - 1) {
                result.append(", ")
            }
            i++
        }
        return result.toString()
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = organization,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Text(
                text = contact,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF7B1FA2),
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            // Manual string building for services
            Text(
                text = "Services: " + buildServicesString(services),
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF888888),
                fontSize = 12.sp
            )
        }
    }
}

// ALERTS SCREEN
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertsScreen(onBack: () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Security Alerts",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF1976D2)
                        ),
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        }
                    )
                }
            ) { paddingValues ->
                AlertsContent(modifier = Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun AlertsContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Alerts",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Current Security Alerts",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "Stay informed about latest cyber threats",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // High Priority Alerts
        Text(
            text = "High Priority Alerts",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD32F2F)
        )

        AlertCard(
            title = "Ransomware Attack Wave",
            severity = "HIGH",
            severityColor = Color(0xFFD32F2F),
            description = "New ransomware variant targeting government institutions and businesses in Malawi. Encrypts files and demands payment in cryptocurrency.",
            example = "Example: You receive an email with a fake invoice attachment. Once opened, it encrypts all your files and displays a ransom note.",
            recommendations = arrayOf(
                "Backup important data regularly",
                "Don't open suspicious email attachments",
                "Keep antivirus software updated",
                "Use strong, unique passwords"
            )
        )

        AlertCard(
            title = "Phishing Campaign - Bank Impersonation",
            severity = "HIGH",
            severityColor = Color(0xFFD32F2F),
            description = "Sophisticated phishing campaign impersonating major Malawian banks. Attackers are sending SMS and emails with fake login links.",
            example = "Example: SMS claiming 'Your bank account has been suspended. Click here to verify your identity.' The link leads to a fake bank login page.",
            recommendations = arrayOf(
                "Verify sender email addresses carefully",
                "Never click links in unsolicited messages",
                "Contact your bank directly if unsure",
                "Enable two-factor authentication"
            )
        )

        // Medium Priority Alerts
        Text(
            text = "Medium Priority Alerts",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFF9800),
            modifier = Modifier.padding(top = 8.dp)
        )

        AlertCard(
            title = "Social Media Account Hijacking",
            severity = "MEDIUM",
            severityColor = Color(0xFFFF9800),
            description = "Increase in social media account takeovers targeting public figures and businesses in Malawi.",
            example = "Example: You receive a message from a friend's compromised account asking for money or personal information.",
            recommendations = arrayOf(
                "Use strong, unique passwords for each account",
                "Enable two-factor authentication",
                "Be cautious of suspicious messages",
                "Regularly review account security settings"
            )
        )

        AlertCard(
            title = "Fake Mobile Money Transactions",
            severity = "MEDIUM",
            severityColor = Color(0xFFFF9800),
            description = "Scammers pretending to be mobile money agents asking for PIN numbers or verification codes.",
            example = "Example: Caller claims to be from your mobile network provider and asks for your mobile money PIN to 'resolve an issue'.",
            recommendations = arrayOf(
                "Never share your PIN with anyone",
                "Mobile money agents will never ask for your PIN",
                "Verify caller identity with official channels",
                "Use official mobile money apps only"
            )
        )

        // Low Priority Alerts
        Text(
            text = "Low Priority Alerts",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4CAF50),
            modifier = Modifier.padding(top = 8.dp)
        )

        AlertCard(
            title = "Fake Online Shopping Websites",
            severity = "LOW",
            severityColor = Color(0xFF4CAF50),
            description = "Increase in fake e-commerce websites offering unrealistic discounts on popular products.",
            example = "Example: Website offering brand new smartphones at 80% discount. After payment, no product is delivered and contact is lost.",
            recommendations = arrayOf(
                "Verify website authenticity before purchasing",
                "Check for secure HTTPS connection",
                "Read customer reviews and ratings",
                "Use trusted payment methods"
            )
        )

        AlertCard(
            title = "Tech Support Scams",
            severity = "LOW",
            severityColor = Color(0xFF4CAF50),
            description = "Cold calls claiming to be from Microsoft or Apple support about 'infected computers'.",
            example = "Example: Caller says your computer has a virus and asks for remote access to 'fix' it, then installs malware or demands payment.",
            recommendations = arrayOf(
                "Legitimate companies don't make unsolicited calls",
                "Never grant remote access to unknown callers",
                "Hang up and contact official support directly",
                "Keep your computer security updated"
            )
        )

        // Important Notice
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Alert Guidelines",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "• HIGH: Immediate action required - significant threat active\n" +
                            "• MEDIUM: Increased vigilance needed - emerging threats\n" +
                            "• LOW: Awareness recommended - common scams\n" +
                            "• Report suspicious activities immediately\n" +
                            "• Keep security software updated regularly",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF666666),
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun AlertCard(
    title: String,
    severity: String,
    severityColor: Color,
    description: String,
    example: String,
    recommendations: Array<String>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header with severity
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(severityColor)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = severity,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Example Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "Example:",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1976D2),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = example,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF666666),
                        lineHeight = 16.sp
                    )
                }
            }

            // Recommendations
            Text(
                text = "Recommended Actions:",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50),
                modifier = Modifier.padding(bottom = 4.dp, top = 8.dp)
            )
            Column {
                for (recommendation in recommendations) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "• ",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF4CAF50),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = recommendation,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF666666),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

// REPORT INCIDENT SCREEN
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportIncidentScreen(onBack: () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Report Cyber Incident",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF1976D2)
                        ),
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        }
                    )
                }
            ) { paddingValues ->
                ReportIncidentContent(modifier = Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun ReportIncidentContent(modifier: Modifier = Modifier) {
    var incidentType by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var contactInfo by remember { mutableStateOf("") }
    var isUrgent by remember { mutableStateOf(false) }
    var showTypeOptions by remember { mutableStateOf(false) }

    // Alternative to listOf - using array instead
    val incidentTypes = arrayOf(
        "Phishing Attack",
        "Malware Infection",
        "Data Breach",
        "Unauthorized Access",
        "Social Engineering",
        "DDoS Attack",
        "Ransomware",
        "Other"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Incident Type Selection
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Incident Type *",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Simple clickable field instead of dropdown
                OutlinedTextField(
                    value = incidentType,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showTypeOptions = true },
                    placeholder = { Text("Select incident type") }
                )

                // Show type options when clicked
                if (showTypeOptions) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        // Fixed: Properly iterate through the array
                        for (type in incidentTypes) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        incidentType = type
                                        showTypeOptions = false
                                    }
                                    .padding(vertical = 12.dp, horizontal = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color(0xFF1976D2))
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = type,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF333333)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Description
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Incident Description *",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    placeholder = { Text("Please provide detailed description of the incident...") },
                    singleLine = false,
                    maxLines = 5
                )
            }
        }

        // Location
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Location",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Where did this incident occur?") }
                )
            }
        }

        // Contact Information
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Your Contact Information *",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = contactInfo,
                    onValueChange = { contactInfo = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Email or phone number for follow-up") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
            }
        }

        // Urgency Level
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Urgency Level",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Emergency (Immediate response required)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF666666)
                    )
                    Checkbox(
                        checked = isUrgent,
                        onCheckedChange = { isUrgent = it }
                    )
                }
            }
        }

        // Submit Button
        Button(
            onClick = {
                // Handle form submission
                // Validate and submit the incident report
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Submit Incident Report",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Important Notice
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Important Notice",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "• All reports are treated with confidentiality\n" +
                            "• Emergency incidents will receive immediate attention\n" +
                            "• You will receive a response within 24 hours\n" +
                            "• For immediate threats, call emergency contacts",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF666666),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

// CONTACT SUPPORT SCREEN
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactSupportScreen(onBack: () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Contact Support",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF1976D2)
                        ),
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        }
                    )
                }
            ) { paddingValues ->
                ContactSupportContent(modifier = Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun ContactSupportContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Quick Support & Help",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Get immediate assistance from relevant authorities",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Regulatory Bodies Section
        Text(
            text = "Regulatory Bodies",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )

        SupportContactCard(
            organization = "MACRA",
            fullName = "Malawi Communications Regulatory Authority",
            phone = "+265 1 772 000",
            email = "info@macra.org.mw",
            website = "www.macra.org.mw",
            description = "Telecommunications and cyber regulation",
            color = Color(0xFF2196F3)
        )

        SupportContactCard(
            organization = "YONECO",
            fullName = "Youth Net and Counselling",
            phone = "+265 1 754 444",
            email = "info@yoneco.org.mw",
            website = "www.yoneco.org.mw",
            description = "Youth protection and cyber safety",
            color = Color(0xFF4CAF50)
        )

        // Government Ministries Section
        Text(
            text = "Government Ministries",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        SupportContactCard(
            organization = "Ministry of Gender",
            fullName = "Ministry of Gender, Community Development and Social Welfare",
            phone = "+265 1 770 001",
            email = "info@gender.gov.mw",
            website = "www.gender.gov.mw",
            description = "Gender-based violence and child protection",
            color = Color(0xFF9C27B0)
        )

        SupportContactCard(
            organization = "Ministry of Information",
            fullName = "Ministry of Information and Digitalization",
            phone = "+265 1 789 333",
            email = "info@information.gov.mw",
            website = "www.information.gov.mw",
            description = "Digital safety and information security",
            color = Color(0xFFFF9800)
        )

        // Law Enforcement Section
        Text(
            text = "Law Enforcement",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        SupportContactCard(
            organization = "Cyber Crime Unit",
            fullName = "Malawi Police Service - Cyber Crime Division",
            phone = "+265 1 797 000",
            email = "cybercrime@police.gov.mw",
            website = "www.police.gov.mw",
            description = "Digital crime investigation and prevention",
            color = Color(0xFFF44336)
        )

        // Support Organizations Section
        Text(
            text = "Support Organizations",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(top = 8.dp)
        )

        SupportContactCard(
            organization = "Child Helpline",
            fullName = "National Child Helpline",
            phone = "116",
            email = "childhelp@malawi.gov.mw",
            website = "",
            description = "24/7 support for children in distress",
            color = Color(0xFFFF5722)
        )

        SupportContactCard(
            organization = "Victim Support",
            fullName = "Victim Support Unit",
            phone = "+265 1 794 000",
            email = "victimsupport@police.gov.mw",
            website = "",
            description = "Support for victims of cyber crimes",
            color = Color(0xFF607D8B)
        )

        // Important Notice
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Important Information",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "• All contacts are available during business hours (8:00 AM - 5:00 PM)\n" +
                            "• Emergency services operate 24/7\n" +
                            "• For immediate threats, call emergency numbers first\n" +
                            "• Keep your incident reference numbers for follow-up",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF666666),
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun SupportContactCard(
    organization: String,
    fullName: String,
    phone: String,
    email: String,
    website: String,
    description: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle contact selection */ },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header with colored accent
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = organization,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Full Name
            Text(
                text = fullName,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 4.dp)
            )

            // Description
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF888888),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Contact Details
            ContactDetailRow("Phone", phone)
            ContactDetailRow("Email", email)

            // Fixed: Check if website is not empty before displaying
            if (website != "") {
                ContactDetailRow("Website", website)
            }
        }
    }
}

@Composable
fun ContactDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.width(80.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF1976D2),
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCyberSecurityApp() {
    CyberSecurityApp()
}

@Preview(showBackground = true)
@Composable
fun PreviewContactSupportScreen() {
    ContactSupportScreen(onBack = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewReportIncidentScreen() {
    ReportIncidentScreen(onBack = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertsScreen() {
    AlertsScreen(onBack = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewResourcesScreen() {
    ResourcesScreen(onBack = {})
}