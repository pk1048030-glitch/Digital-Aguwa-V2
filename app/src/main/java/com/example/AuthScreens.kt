package com.example

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

// ==========================
// TRANSLATION ENGINE
// ==========================
object Localizer {
    private val translations = mapOf(
        "en" to mapOf(
            "app_title" to "Digital Aguwa",
            "app_tagline" to "Matchmaking app for Tier-2/3 & Rural India",
            "mediator_dashboard" to "MEDIATOR DASHBOARD",
            "welcome_user" to "Namaste Pankaj!",
            "welcome_sub" to "Demo only: use fictional information. Profiles are temporary and not verified.",
            "managed" to "MANAGED",
            "profiles_unit" to "Profiles",
            "matches" to "MATCHES",
            "fixed" to "Fixed",
            "community_aguwa" to "COMMUNITY AGUWA: Pankaj Kumar",
            "pancahyat_status" to "Panchayat: Konar (Rohtas)",
            "successful_matches_title" to "Successful Panchayat Matches",
            "successful_matches_desc" to "This demo does not track completed matches.",
            "three_matches" to "0 Matches",
            "register_new" to "REGISTER NEW COMMUNITY CANDIDATE",
            "add_candidate_action" to "Add Candidate Profile & Set Passcode",
            "protocol_title" to "Demo safety notice",
            "protocol_desc" to "Demo only. The PIN is not a security mechanism. Do not enter real personal data.",
            "aguwa_cockpit" to "Aguwa Cockpit",
            "local_directory" to "Local Directory",
            "sanskriti_ai" to "Demo Match",
            "login_title" to "Digital Aguwa Login",
            "login_sub" to "Rural India's Trust-Centered Matrimony Platform",
            "phone_lbl" to "Phone Number (User ID)",
            "phone_placeholder" to "e.g., 9631XXXXXX",
            "password_lbl" to "Password",
            "password_placeholder" to "Enter password",
            "login_btn" to "Login securely",
            "no_acc" to "New Mediator? Create Account",
            "signup_title" to "Traditional Mediator Sign-Up",
            "signup_sub" to "Register your identity to manage hyper-local marriage alliances in your region",
            "name_lbl" to "Full Name",
            "name_placeholder" to "e.g., Pankaj Kumar",
            "dob_lbl" to "Date of Birth",
            "dob_placeholder" to "DD-MM-YYYY (e.g. 15-08-1995)",
            "gender_lbl" to "Gender",
            "bride" to "Bride",
            "groom" to "Groom",
            "caste_lbl" to "Caste / Category",
            "caste_placeholder" to "e.g., Kanu Jat (OBC)",
            "zila_lbl" to "Zila (District)",
            "prakhand_lbl" to "Prakhand (Block)",
            "panchayat_lbl" to "Panchayat",
            "height_lbl" to "Height",
            "height_placeholder" to "e.g. 5'6\"",
            "weight_lbl" to "Weight",
            "weight_placeholder" to "e.g. 62 kg",
            "edu_lbl" to "Education",
            "edu_placeholder" to "e.g. BA B.Ed / ITI Diploma",
            "income_lbl" to "Annual Income",
            "income_placeholder" to "e.g. 3.5 Lakh / Year",
            "privacy_passcode_lbl" to "4-Digit Privacy Passcode",
            "privacy_passcode_placeholder" to "e.g., 9631 (used to lock candidate details)",
            "submit_signup" to "Submit & Create Account",
            "have_acc" to "Already registered? Login",
            "language_title" to "Select App Language",
            "language_sub" to "Choose language for digital mediator dashboard and directory",
            "hindi_option" to "हिंदी (Hindi)",
            "english_option" to "English",
            "logout_msg" to "Logged out successfully!",
            "required_fields_error" to "Please fill in all the required fields correctly!"
        ),
        "hi" to mapOf(
            "app_title" to "डिजिटल अगुआ",
            "app_tagline" to "टियर-२/३ और ग्रामीण भारत के लिए वैवाहिक सेवा",
            "mediator_dashboard" to "मध्यस्थ डैशबोर्ड",
            "welcome_user" to "नमस्ते पंकज!",
            "welcome_sub" to "केवल डेमो: असली व्यक्तिगत जानकारी न डालें। प्रोफाइल अस्थायी और असत्यापित हैं।",
            "managed" to "प्रबंधित",
            "profiles_unit" to "प्रोफाइल",
            "matches" to "सफल मिलान",
            "fixed" to "सफल",
            "community_aguwa" to "सामुदायिक अगुआ: पंकज कुमार",
            "pancahyat_status" to "पंचायत: कोनार (रोहतास)",
            "successful_matches_title" to "सफल पंचायत संबंध मिलान",
            "successful_matches_desc" to "यह डेमो पूर्ण मिलान रिकॉर्ड नहीं करता।",
            "three_matches" to "0 संबंध",
            "register_new" to "नया सामुदायिक उम्मीदवार पंजीकृत करें",
            "add_candidate_action" to "उम्मीदवार प्रोफाइल जोड़ें और पासकोड सेट करें",
            "protocol_title" to "डेमो सुरक्षा सूचना",
            "protocol_desc" to "केवल डेमो। PIN सुरक्षित नहीं है। असली व्यक्तिगत जानकारी न डालें।",
            "aguwa_cockpit" to "अगुआ कॉकपिट",
            "local_directory" to "स्थानीय निर्देशिका",
            "sanskriti_ai" to "डेमो मिलान",
            "login_title" to "डिजिटल अगुआ लॉगिन",
            "login_sub" to "ग्रामीण भारत का विश्वास-केंद्रित वैवाहिक मंच",
            "phone_lbl" to "फोन नंबर (यूज़र आईडी)",
            "phone_placeholder" to "उदा., 9631XXXXXX",
            "password_lbl" to "पासवर्ड",
            "password_placeholder" to "पासवर्ड डालें",
            "login_btn" to "सुरक्षित रूप से लॉगिन करें",
            "no_acc" to "नए मध्यस्थ? नया खाता बनाएं",
            "signup_title" to "पारंपरिक अगुआ पंजीकरण",
            "signup_sub" to "अपने क्षेत्र में पंचायत वैवाहिक गठबंधनों का प्रबंधन करने के लिए पंजीकरण करें",
            "name_lbl" to "पूरा नाम",
            "name_placeholder" to "उदा., पंकज कुमार",
            "dob_lbl" to "जन्म तिथि",
            "dob_placeholder" to "DD-MM-YYYY (उदा. 15-08-1995)",
            "gender_lbl" to "लिंग",
            "bride" to "वधू (कन्या)",
            "groom" to "वर (युवक)",
            "caste_lbl" to "जाति / श्रेणी",
            "caste_placeholder" to "उदा., कानू जाट (ओबीसी)",
            "zila_lbl" to "ज़िला",
            "prakhand_lbl" to "प्रखंड (ब्लॉक)",
            "panchayat_lbl" to "पंचायत",
            "height_lbl" to "लंबाई (की ऊंचाई)",
            "height_placeholder" to "उदा. 5'6\"",
            "weight_lbl" to "वजन",
            "weight_placeholder" to "उदा. 62 किलोग्राम",
            "edu_lbl" to "योग्यता / शिक्षा",
            "edu_placeholder" to "उदा. बीए बीएड / आईटीआई डिप्लोमा",
            "income_lbl" to "वार्षिक आय",
            "income_placeholder" to "उदा. 3.5 लाख / वर्ष",
            "privacy_passcode_lbl" to "4-अंकीय गोपनीयता पासकोड",
            "privacy_passcode_placeholder" to "उदा., 9631 (प्रोफाइल विवरण लॉक करने हेतु)",
            "submit_signup" to "खाता बनाएं और जमा करें",
            "have_acc" to "पहले से पंजीकृत हैं? लॉगिन",
            "language_title" to "ऐप भाषा चुनें",
            "language_sub" to "डिजिटल मध्यस्थ डैशबोर्ड और निर्देशिका की भाषा तय करें",
            "hindi_option" to "हिंदी (Hindi)",
            "english_option" to "English",
            "logout_msg" to "सफलतापूर्वक लॉगआउट किया गया!",
            "required_fields_error" to "कृपया सभी आवश्यक फ़ील्ड सही ढंग से भरें!"
        )
    )

    fun translate(key: String, lang: String): String {
        return translations[lang]?.get(key) ?: translations["en"]?.get(key) ?: key
    }
}

// ==========================
// 1. LOGIN SCREEN
// ==========================
@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: (userId: String, name: String) -> Unit,
    registeredUsers: Map<String, Pair<String, String>>
) {
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftMintBg)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Elegant Traditional Heritage Branding
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.White, shape = CircleShape)
                    .border(2.dp, DeepTeal, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("🤝", fontSize = 42.sp)
            }

            Text(
                text = "Digital Aguwa",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = DeepTeal,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Rural India's Trust-Centered Matrimony Platform",
                fontSize = 13.sp,
                color = SageText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Main Input Container Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, SageBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Sign In to Your Dashboard",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGreyText
                    )

                    // Phone input
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone Number / User ID") },
                        placeholder = { Text("e.g. 9631252114") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone icon", tint = DeepTeal) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Password input
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        placeholder = { Text("Enter password") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password icon", tint = DeepTeal) },
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.CheckCircle else Icons.Default.Info
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = "Toggle password visibility")
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Login Button built elegantly as FAB class container
                    Button(
                        onClick = {
                            if (phone.isBlank() || password.isBlank()) {
                                Toast.makeText(context, "Please fill in all blanks!", Toast.LENGTH_SHORT).show()
                            } else {
                                val userRecord = registeredUsers[phone.trim()]
                                if (userRecord != null && userRecord.second == password) {
                                    Toast.makeText(context, "Welcome back, ${userRecord.first}!", Toast.LENGTH_SHORT).show()
                                    onLoginSuccess(phone, userRecord.first)
                                } else {
                                    Toast.makeText(context, "Incorrect credentials", Toast.LENGTH_LONG).show()
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MintAccent, contentColor = Color(0xFF003731)),
                        shape = RoundedCornerShape(25.dp),
                        border = BorderStroke(1.dp, DeepTeal.copy(alpha = 0.2f))
                    ) {
                        Text("Log in to demo", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Switch to Registration screen button
            Text(
                text = "New Mediator? Create Account",
                fontSize = 14.sp,
                color = DeepTeal,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable { onNavigateToRegister() }
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Traditional hint
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F5F4)),
                border = BorderStroke(1.dp, SageBorder),
                modifier = Modifier.padding(horizontal = 12.dp)
            ) {
                Text(
                    text = "DEMO ONLY. Do not enter real personal information. Accounts and profiles exist only in memory and disappear when the app closes. Demo login: 9631252114 / password.",
                    fontSize = 12.sp,
                    color = SageText,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

// ==========================
// 2. REGISTRATION (SIGN-UP) SCREEN
// ==========================
@Composable
fun RegistrationScreen(
    onNavigateToLogin: () -> Unit,
    onRegisterSuccess: (userId: String, name: String) -> Unit,
    onRegisterUser: (phone: String, name: String, pass: String) -> Boolean
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    // Fields Ask Crucial Matchmaking details
    // Basic Info
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Bride") }
    var dob by remember { mutableStateOf("") }

    // Cultural/Local Details
    var caste by remember { mutableStateOf("") }
    var zila by remember { mutableStateOf("Rohtas") }
    var prakhand by remember { mutableStateOf("Shivsagar") }
    var panchayat by remember { mutableStateOf("Konar") }

    // Physical & Professional
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var education by remember { mutableStateOf("") }
    var annualIncome by remember { mutableStateOf("") }

    // Security Detail
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftMintBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Screen Header
            Text(
                text = "Mediator Sign-Up Form",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = DeepTeal
            )

            Text(
                text = "Demo registration only. Do not enter real personal data. Only name, phone and password are kept temporarily; other fields are not saved.",
                fontSize = 12.sp,
                color = SageText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Basic Info Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SageBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "1. Basic Identity (मूल जानकारी)",
                        fontWeight = FontWeight.Bold,
                        color = DeepTeal,
                        fontSize = 14.sp
                    )
                    
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name (Pankaj is suggested)") },
                        placeholder = { Text("e.g., Pankaj Kumar") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Permanent Phone Number (User ID)") },
                        placeholder = { Text("e.g., 9631252114") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Category Gender:", fontWeight = FontWeight.Bold, color = SageText, fontSize = 13.sp)
                        Row {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = gender == "Bride", onClick = { gender = "Bride" })
                                Text("Bride", fontSize = 13.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = gender == "Groom", onClick = { gender = "Groom" })
                                Text("Groom", fontSize = 13.sp)
                            }
                        }
                    }

                    OutlinedTextField(
                        value = dob,
                        onValueChange = { dob = it },
                        label = { Text("Date of Birth (जन्म तिथि)") },
                        placeholder = { Text("e.g. 15-08-1995") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }

            // Cultural and Location Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SageBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "2. Rural Region & Caste (स्थानीय विवरण)",
                        fontWeight = FontWeight.Bold,
                        color = DeepTeal,
                        fontSize = 14.sp
                    )

                    OutlinedTextField(
                        value = caste,
                        onValueChange = { caste = it },
                        label = { Text("Caste / Category (e.g. Kanu Jat (OBC))") },
                        placeholder = { Text("e.g., Bhumihar / Yadav (OBC)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    OutlinedTextField(
                        value = zila,
                        onValueChange = { zila = it },
                        label = { Text("District / Zila") },
                        placeholder = { Text("e.g. Rohtas") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    OutlinedTextField(
                        value = prakhand,
                        onValueChange = { prakhand = it },
                        label = { Text("Block / Prakhand") },
                        placeholder = { Text("e.g. Shivsagar") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    OutlinedTextField(
                        value = panchayat,
                        onValueChange = { panchayat = it },
                        label = { Text("Gram Panchayat") },
                        placeholder = { Text("e.g. Konar") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }

            // Physical & Professional details
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SageBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "3. Physical & Education Measures",
                        fontWeight = FontWeight.Bold,
                        color = DeepTeal,
                        fontSize = 14.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = height,
                            onValueChange = { height = it },
                            label = { Text("Height") },
                            placeholder = { Text("5'7\"") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            shape = RoundedCornerShape(8.dp)
                        )

                        OutlinedTextField(
                            value = weight,
                            onValueChange = { weight = it },
                            label = { Text("Weight") },
                            placeholder = { Text("65 kg") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            shape = RoundedCornerShape(8.dp)
                        )
                    }

                    OutlinedTextField(
                        value = education,
                        onValueChange = { education = it },
                        label = { Text("Education Degree") },
                        placeholder = { Text("e.g. B.Sc Agriculture / BA") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    OutlinedTextField(
                        value = annualIncome,
                        onValueChange = { annualIncome = it },
                        label = { Text("Annual Income (Lakh/Year)") },
                        placeholder = { Text("e.g. 4.5 Lakhs") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }

            // Security Details
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SageBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "4. Private Shields & Security",
                        fontWeight = FontWeight.Bold,
                        color = DeepTeal,
                        fontSize = 14.sp
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Create demo password (not secure)") },
                        placeholder = { Text("Use minimum 6 letters") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    Text("Demo account details are temporary. Other registration fields are not saved.", color = SageText, fontSize = 12.sp)
                }
            }

            // Buttons Block
            Button(
                onClick = {
                    val normalizedPhone = phone.trim()
                    val error = validateRegistration(name, normalizedPhone, password)
                    if (error != null) {
                        Toast.makeText(context, error, Toast.LENGTH_LONG).show()
                    } else if (!onRegisterUser(normalizedPhone, name.trim(), password)) {
                        Toast.makeText(context, "This phone number is already registered", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Demo account created for this session", Toast.LENGTH_SHORT).show()
                        onRegisterSuccess(normalizedPhone, name.trim())
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MintAccent, contentColor = Color(0xFF003731)),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.dp, DeepTeal.copy(alpha = 0.2f))
            ) {
                Text("Submit & Create Account 🔐", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }

            // Switch to Login screen text
            Text(
                text = "Already registered? Login",
                fontSize = 14.sp,
                color = DeepTeal,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable { onNavigateToLogin() }
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ==========================
// 3. LANGUAGE SELECTION SCREEN
// ==========================
@Composable
fun LanguageSelectionScreen(
    onLanguageSelected: (lang: String) -> Unit,
    activeName: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftMintBg)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.White, shape = CircleShape)
                    .border(2.dp, DeepTeal, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("🗣️", fontSize = 48.sp)
            }

            Text(
                text = "Namaste $activeName!",
                fontSize = 26.sp,
                fontWeight = FontWeight.Black,
                color = DeepTeal,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Choose a language for the dashboard. Some screens are currently available only in English.",
                fontSize = 14.sp,
                color = SageText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Hindi (Hindi) card selection
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLanguageSelected("hi") },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.dp, MintAccent),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "हिंदी (Hindi)",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepTeal
                        )
                        Text(
                            text = "स्थानीय भाषा और हिंदी दिशा-निर्देश निर्देश",
                            fontSize = 11.sp,
                            color = SageText
                        )
                    }
                    Text("अ", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = DeepTeal)
                }
            }

            // English card selection
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLanguageSelected("en") },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SageBorder),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "English",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = SageText
                        )
                        Text(
                            text = "Standard dashboard navigation in English",
                            fontSize = 11.sp,
                            color = SageText
                        )
                    }
                    Text("A", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = SageText)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
