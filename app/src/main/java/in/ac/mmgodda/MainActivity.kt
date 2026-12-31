package in.ac.mmgodda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val CollegeGreen = Color(0xFF174B38)
private val CollegeMagenta = Color(0xFFC21870)
private val CollegeBlue = Color(0xFF123A91)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CollegeApp() }
    }
}

@Composable
fun CollegeApp() {
    var hindi by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Home") }
    var admin by remember { mutableStateOf(false) }
    val names = if (hindi) listOf("मुख्य पृष्ठ","परिचय","पाठ्यक्रम","नामांकन","सूचनाएँ","परिणाम","संपर्क") else
        listOf("Home","About","Academics","Admission","Notices","Results","Contact")
    val pages = listOf("Home","About","Academics","Admission","Notices","Results","Contact")
    MaterialTheme(colorScheme = lightColorScheme(primary = CollegeGreen, secondary = CollegeMagenta)) {
        Scaffold(
            topBar = {
                Column(Modifier.fillMaxWidth().background(CollegeGreen).padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("MAHILA MAHAVIDYALAYA", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                            Text("GODDA, JHARKHAND", color = Color.White, fontSize = 12.sp)
                            Text("AISHE C-45383  •  NAAC Grade B", color = Color(0xFFE4EDE8), fontSize = 11.sp)
                        }
                        TextButton(onClick = { hindi = !hindi }) {
                            Text(if (hindi) "EN" else "हिन्दी", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(if (hindi) "महिला महाविद्यालय, गोड्डा में आपका स्वागत है" else "Welcome to Mahila Mahavidyalaya, Godda",
                        color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                }
            },
            bottomBar = {
                NavigationBar {
                    val navPages = listOf("Home","Academics","Notices","Contact")
                    val navLabels = if (hindi) listOf("होम","पाठ्यक्रम","सूचनाएँ","संपर्क") else navPages
                    navPages.forEachIndexed { i, p ->
                        NavigationBarItem(
                            selected = selected == p,
                            onClick = { selected = p; admin = false },
                            icon = { Icon(when(p) { "Home" -> Icons.Default.Home; "Academics" -> Icons.Default.MenuBook; "Notices" -> Icons.Default.Notifications; else -> Icons.Default.Call }, null) },
                            label = { Text(navLabels[i], fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(if (admin) (if(hindi) "प्रशासक क्षेत्र" else "Administrator area") else (if(hindi) "महाविद्यालय पोर्टल" else "College portal"),
                        Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    TextButton(onClick = { admin = !admin }) {
                        Text(if (admin) (if(hindi) "छात्र दृश्य" else "Student view") else (if(hindi) "एडमिन दृश्य" else "Admin view"))
                    }
                }
                Spacer(Modifier.height(12.dp))
                if (admin) {
                    AdminPanel(hindi)
                } else {
                    when (selected) {
                        "Home" -> HomePage(hindi, onSelect = { selected = it })
                        "About" -> InfoPage(if(hindi) "महाविद्यालय का परिचय" else "About the College",
                            if(hindi) "महिला महाविद्यालय, गोड्डा की स्थापना 5 सितंबर 1983 को हुई थी।" else
                                "Mahila Mahavidyalaya, Godda was established on 5 September 1983.")
                        "Academics" -> AcademicsPage(hindi)
                        "Admission" -> InfoPage(if(hindi) "नामांकन" else "Admission",
                            if(hindi) "नामांकन, पात्रता और तिथियों की नवीनतम जानकारी आधिकारिक वेबसाइट पर देखें।" else
                                "Please check the official college website for current admission notices, eligibility and dates.")
                        "Notices" -> InfoPage(if(hindi) "सूचना पट्ट" else "Notice Board",
                            if(hindi) "यहाँ प्रशासक द्वारा प्रकाशित आधिकारिक सूचनाएँ दिखाई जाएँगी। अभी लाइव सूचना सेवा जुड़ी नहीं है।" else
                                "Official notices published by the administrator will appear here. Live notice service is not connected yet.")
                        "Results" -> InfoPage(if(hindi) "परीक्षा एवं परिणाम" else "Examinations & Results",
                            if(hindi) "परीक्षा कार्यक्रम और परिणाम के लिए आधिकारिक विश्वविद्यालय/कॉलेज पोर्टल देखें।" else
                                "Use the official university or college portal for examination schedules and results.")
                        else -> InfoPage(if(hindi) "संपर्क" else "Contact",
                            "Mahila Mahavidyalaya, Godda, Jharkhand\nOfficial website: https://mmgodda.ac.in")
                    }
                }
                Spacer(Modifier.height(16.dp))
                TextButton(onClick = { selected = "About"; admin = false }) {
                    Text(if(hindi) "महाविद्यालय के बारे में" else "About the college")
                }
            }
        }
    }
}

@Composable
private fun HomePage(hindi: Boolean, onSelect: (String) -> Unit) {
    Image(
        painter = painterResource(id = R.drawable.college_banner),
        contentDescription = if (hindi) "महाविद्यालय बैनर" else "College banner",
        modifier = Modifier.fillMaxWidth().height(170.dp),
        contentScale = ContentScale.Crop
    )
    Spacer(Modifier.height(12.dp))
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF4F7F5)), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(18.dp)) {
            Text(if(hindi) "शिक्षा • सशक्तिकरण • उत्कृष्टता" else "Education • Empowerment • Excellence",
                color = CollegeGreen, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(if(hindi) "महाविद्यालय की जानकारी और छात्र सेवाओं तक आसान पहुँच।" else
                "Quick access to college information and student services.")
        }
    }
    Spacer(Modifier.height(16.dp))
    val items = if (hindi) listOf("परिचय","पाठ्यक्रम","नामांकन","सूचनाएँ","परिणाम","संपर्क") else
        listOf("About College","Academics","Admission","Notices","Results","Contact")
    val targets = listOf("About","Academics","Admission","Notices","Results","Contact")
    items.chunked(2).forEachIndexed { rowIndex, rowItems ->
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            rowItems.forEachIndexed { colIndex, title ->
                val index = rowIndex * 2 + colIndex
                Card(Modifier.weight(1f).padding(bottom = 10.dp).clickable { onSelect(targets[index]) },
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F2))) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Icon(when(index) { 0 -> Icons.Default.School; 1 -> Icons.Default.MenuBook; 2 -> Icons.Default.HowToReg; 3 -> Icons.Default.Notifications; 4 -> Icons.Default.Assessment; else -> Icons.Default.Call },
                            null, tint = CollegeGreen, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    }
                }
            }
        }
    }
    Text("mmgodda.ac.in", color = CollegeBlue, fontWeight = FontWeight.Medium)
}

@Composable
private fun AcademicsPage(hindi: Boolean) {
    InfoPage(if(hindi) "स्नातक पाठ्यक्रम" else "Undergraduate Programmes",
        "• Bachelor of Arts (B.A.)\n• Bachelor of Science (B.Sc.)")
    Spacer(Modifier.height(8.dp))
    InfoPage(if(hindi) "विभाग" else "Departments",
        "Arts: Hindi, English, History, Political Science, Economics, Sociology, Psychology, Sanskrit, Urdu, Philosophy, Music, Home Science.\n\nScience: Physics, Chemistry, Mathematics, Botany, Zoology.")
}

@Composable
private fun InfoPage(title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF3F6F4))) {
        Column(Modifier.fillMaxWidth().padding(18.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 19.sp, color = CollegeGreen)
            Spacer(Modifier.height(10.dp))
            Text(body, lineHeight = 22.sp)
        }
    }
}

@Composable
private fun AdminPanel(hindi: Boolean) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF3F6F4))) {
        Column(Modifier.padding(18.dp)) {
            Icon(Icons.Default.AdminPanelSettings, null, tint = CollegeGreen, modifier = Modifier.size(34.dp))
            Text(if(hindi) "एकल प्रशासक लॉगिन" else "Single Administrator Login", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(username, { username = it }, label = { Text(if(hindi) "प्रशासक आईडी" else "Administrator ID") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(if (hindi) "पासवर्ड" else "Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Text(if(hindi) "लॉगिन और डेटा प्रबंधन सर्वर कनेक्शन के बाद सक्रिय होंगे।" else
                "Login and data management will be enabled after secure server integration.", fontSize = 12.sp, color = Color.Gray)
            Spacer(Modifier.height(12.dp))
            listOf("Publish notices","Manage admission information","Update academic calendar","Manage student records","Update attendance","Publish results").forEach {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.CheckCircle, null, tint = CollegeGreen, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(it, fontSize = 14.sp)
                }
            }
        }
    }
}
