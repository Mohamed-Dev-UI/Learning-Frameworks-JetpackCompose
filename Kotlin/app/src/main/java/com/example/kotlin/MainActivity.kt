package com.example.kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.kotlin.ui.theme.KotlinTheme

//**************************************************************************************************

/*// Introduction
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    CustomText(
                        text = "Mohamed",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun CustomText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = Typography.headlineLarge,
        modifier = modifier
    )
}

@Composable
fun DisplayPerson(person: Person) {
    Row(
        modifier = Modifier
            .background(Color.LightGray)
            .fillMaxWidth()
            .padding(24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = person.age.toString(),
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = person.firstName
        )
        Text(
            text = person.lastName
        )
    }
}*/

//**************************************************************************************************

/* // Columns & Rows
@Composable
fun AddSurface() {
    Surface(modifier = Modifier
        .width(200.dp)
        .height(50.dp),
        color = MaterialTheme.colorScheme.tertiary
    ) {  }
}

@Composable
fun ColumnScope.CustomItem(weight: Float, color: Color = MaterialTheme.colorScheme.primary) {
    Surface(modifier = Modifier
        .width(200.dp)
        .weight(weight),
        color = color
    ) {  }
}

@Composable
fun RowScope.CustomItem(weight: Float, color: Color = MaterialTheme.colorScheme.primary) {
    Surface(
        modifier = Modifier
            .height(40.dp)
            .weight(weight),
        color = color
    ) {  }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        AddSurface()
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            CustomItem(1f)
            CustomItem(3f, MaterialTheme.colorScheme.secondary)
        }
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CustomItem(1f)
            CustomItem(3f, MaterialTheme.colorScheme.secondary)
        }
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            Surface(
                modifier = Modifier
                    .height(90.dp)
                    .width(50.dp),
                color = Color.Yellow
            ) {  }
            Surface(
                modifier = Modifier
                    .height(90.dp)
                    .width(50.dp),
                color = Color.Yellow
            ) {  }
        }
    }
}*/

//**************************************************************************************************

/*// Box
@Composable
fun TryBox() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .background(Color.Cyan)
        ) {
            Box(
                modifier = Modifier
                    .background(Color.Gray)
                    .height(40.dp)
                    .width(50.dp)
            )
            Text(text = "Hello Android!", fontSize = 40.sp)
        }
        Box(
            modifier = Modifier
                .background(Color.Blue)
                .height(10.dp)
                .width(100.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        TryBox()
    }
}*/

//**************************************************************************************************

/*// Text Customization
@Composable
fun ShowText() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(
            text = "Hello, Android!",
            modifier = Modifier
                .padding(40.dp)
                .width(200.dp)
                .background(MaterialTheme.colorScheme.primary),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Project Name: ${stringResource(R.string.app_name)}",
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primary)
                .padding(10.dp)
                .horizontalScroll(rememberScrollState()),
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = MaterialTheme.typography.headlineLarge.fontSize,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
            letterSpacing = 10.sp,
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.Justify,
            lineHeight = MaterialTheme.typography.headlineLarge.lineHeight,
            overflow = TextOverflow.Ellipsis,
            softWrap = false,
            maxLines = 2,
            minLines = 1
        )
        Text(
            text = "User can create new task from empty template or from previous created tasks that user can choose which attribute will be inherited from the targeted task or from tasks paid from the store.",
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
fun CustomText() {
    val errorColor = MaterialTheme.colorScheme.error
    Text(
        text = buildAnnotatedString {
            withStyle(
                style = ParagraphStyle(
                    textAlign = TextAlign.Center,
                    textDirection = TextDirection.Ltr,
                    lineHeight = 20.sp,
                    textIndent = TextIndent(50.sp),
                    platformStyle = PlatformParagraphStyle(true),
                    lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.Both),
                    lineBreak = LineBreak.Simple,
                    hyphens = Hyphens.Auto,
                    textMotion = TextMotion.Animated
                )
            ) {
                withStyle(
                    style = SpanStyle(
                        color = errorColor,
                        fontSize = 80.sp,
                        fontWeight = FontWeight.Medium
                    )
                ) {
                    append("A")
                }
                withStyle(
                    style = SpanStyle(
                        color = errorColor
                    )
                ) {
                    append("B")
                }
                append("C")
                append("D")
                append('.')
            }
        },
        fontSize = 50.sp,
        modifier = Modifier
            .fillMaxSize()
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        ShowText()
        CustomText()
    }
}*/

//**************************************************************************************************

/*// Text Selection
@Composable
fun CustomText() {
    SelectionContainer {
        Column {
            Text("Hello, World!")
            DisableSelection {
                Text("Hello, World!")
            }
            Text("Hello, World!")
        }
    }
}*/

//**************************************************************************************************

/*// Superscript\Subscript Text
@Composable
fun ShiftedText(normalText: String, shiftedText: String, shiftStyle: BaselineShift) {
    Text(
        buildAnnotatedString {
            withStyle(
                SpanStyle(
                    fontSize = MaterialTheme.typography.headlineLarge.fontSize
                )
            ) {
                append(normalText)
            }
            withStyle(
                SpanStyle(
                    fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                    fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
                    baselineShift = shiftStyle
                )
            ) {
                append(shiftedText)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        Surface(
            color = Color.White,
            modifier = Modifier.fillMaxSize()
        ) {
            ShiftedText("Hello", "World!", BaselineShift.Superscript)
        }
    }
}*/

//**************************************************************************************************

/*// Text Fields
@Composable
fun MyTextField() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var text by remember { mutableStateOf("") }
        var valueChanged by remember { mutableStateOf(false) }
        fun checkValue() = text.length > 5
        TextField(
            value = text,
            onValueChange = { newText ->
                text = newText
                valueChanged = true
            },
            modifier = Modifier
                .fillMaxWidth(),
            enabled = true,
            readOnly = false,
            textStyle = MaterialTheme.typography.bodyLarge,
            label = {
                Text(
                    text = "E-Mail"
                )
            },
            placeholder = {
                Text(
                    text = "Enter your E-Mail..."
                )
            },
            leadingIcon = {
                Icon(
                    contentDescription = "Email",
                    imageVector = Icons.Filled.Email
                )
            },
            trailingIcon = {
                if (checkValue()) {
                    Icon(
                        contentDescription = "Check",
                        imageVector = Icons.Filled.Check,
                        tint = Color.Green
                    )
                }
            },
            prefix = {
                Text(
                    text = "->"
                )
            },
            suffix = {
                Text(
                    text = ".com"
                )
            },
            supportingText = {
                Text(
                    text = "*Make sure that entered email is correct before proceeding."
                )
            },
            isError = (!checkValue()) && valueChanged,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    Log.d("Ime Action", "E-Mail Sent.")
                }
            ),
            singleLine = true
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        MyTextField()
    }
}*/

//**************************************************************************************************

/*// Password Text Field
@Composable
fun PasswordField() {
    Box(
        modifier = Modifier
            .padding(50.dp, 0.dp),
        contentAlignment = Alignment.Center
    ) {
        var password by rememberSaveable { mutableStateOf("") }
        var passwordVisibility by remember { mutableStateOf(false) }

        val icon = if(passwordVisibility) R.drawable.eye else R.drawable.eye_closed
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            placeholder = {
                Text("Password")
            },
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text("Password")
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisibility =!passwordVisibility
                    }
                ) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = "Password Visibility"
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = if(passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        PasswordField()
    }
}*/

//**************************************************************************************************

/*// Buttons & Toasts
@Composable
fun MyButton() {
    val context = LocalContext.current
    Column {
        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "Thanks for clicking!",
                    Toast.LENGTH_LONG
                ).show()
            }
        ) {
            Text(
                text = "Click Me!"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyButtonPreview() {
    MyButton()
}*/

//**************************************************************************************************

/*// Gradiant Button
@Composable
fun GradiantButton(
    text: String,
    textColor: Color,
    gradient: Brush,
    onClick: () -> Unit
) {
    Button(
        onClick = { onClick() },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .background(gradient)
                .padding(16.dp, 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = text, color = textColor)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        GradiantButton("Button", Color.White, Brush.horizontalGradient(
            colors = listOf(
                Color.Red,
                Color.Yellow
            )
        )) {  }
    }
}*/

//**************************************************************************************************

/*// Lazy Column
@Composable
fun MyLazyColumn() {
    val personRepository = PersonRepository()
    val getData = personRepository.getAllData()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items = getData) { person ->
            DisplayPerson(person = person)
        }
    }
}

@Composable
fun MyLazyColumn2() {
    val personRepository = PersonRepository()
    val getData = personRepository.getAllData()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(
            items = getData,
            key = { index, person ->
                person.id
                index
            }
        ) { index, person ->
            Log.d("MainActivity", index.toString())
            DisplayPerson(person = person)
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MyStickyHeaderLazyColumn() {
    val sections = arrayOf("A", "B", "C", "D", "E", "F", "G")
    LazyColumn(
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        sections.forEach { section ->
            stickyHeader {
                Text(
                    text = "Section $section",
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(12.dp)
                )
            }
            items(10) {
                SelectionContainer {
                    Text(
                        text = "Item $it from the section $section",
                        modifier = Modifier
                            .padding(12.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        MyLazyColumn()
    }
}*/

//**************************************************************************************************

/*// Circular Indicator Component
fun DrawScope.circularIndicator(
    canvasSize: Size,
    color: Color,
    startAngle: Float = 120f,
    sweepAngle: Float = 240f,
    strokeWidth: Float,
    cap: StrokeCap = StrokeCap.Round
) {
    drawArc(
        size = canvasSize,
        color = color,
        startAngle = startAngle,
        sweepAngle = sweepAngle,
        useCenter = false,
        style = Stroke(
            width = strokeWidth,
            cap = cap
        ),
        topLeft = Offset(
            x = (size.width - canvasSize.width) / 2f,
            y = (size.height - canvasSize.height) / 2f
        )
    )
}

@Composable
fun CircularIndicatorWithTextCentered(
    value: Float = 20f,
    maxValue: Float = 100f,
    strokeWidth: Float = 100f,
    backgroundIndicatorColor: Color = MaterialTheme.colorScheme.primaryContainer,
    foregroundIndicatorColor: Color = MaterialTheme.colorScheme.primary,
    cap: StrokeCap = StrokeCap.Round,
    title: String = "Title",
    titleStyle: TextStyle =  MaterialTheme.typography.headlineSmall,
    spacing: Dp = 16.dp,
    suffix: String = "$",
    valueStyle: TextStyle = MaterialTheme.typography.headlineLarge,
) {
    val allowedValue = if (value < maxValue) value else maxValue
    val maxSweepAngle = 240f
    val animationDuration = 2000
    val sweepAngle by animateFloatAsState(
        targetValue = (allowedValue / maxValue) * maxSweepAngle,
        label = "Animated Circular Indicator",
        animationSpec = tween(animationDuration)
    )
    val textValue by animateFloatAsState(
        targetValue = value,
        label = "Text Value",
        animationSpec = tween(animationDuration)
    )
    val textColor by animateColorAsState(
        targetValue = if (value == 0f) valueStyle.color.copy(alpha = 0.3f) else valueStyle.color,
        label = "Text Color",
        animationSpec = tween(animationDuration)
    )
    Column(
        modifier = Modifier
            .size(300.dp)
            .drawBehind {
                val componentSize = size / 1.25f
                circularIndicator(
                    canvasSize = componentSize,
                    color = backgroundIndicatorColor,
                    startAngle = 150f,
                    sweepAngle = maxSweepAngle,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
                circularIndicator(
                    canvasSize = componentSize,
                    color = foregroundIndicatorColor,
                    startAngle = 150f,
                    sweepAngle = sweepAngle,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
                circularIndicator(
                    canvasSize = componentSize,
                    color = foregroundIndicatorColor.copy(red = 0.5f),
                    startAngle = 150f,
                    sweepAngle = sweepAngle / 2,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            fontStyle = titleStyle.fontStyle,
            fontSize = titleStyle.fontSize,
            fontWeight = titleStyle.fontWeight,
            color = titleStyle.color,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier
                .height(spacing)
        )
        Text(
            text = "${textValue.round(1)} $suffix",
            fontStyle = valueStyle.fontStyle,
            fontSize = valueStyle.fontSize,
            fontWeight = valueStyle.fontWeight,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun MyCircularIndicator() {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var value by remember { mutableStateOf("") }
        var valueError by remember { mutableStateOf(false) }
        var maxValue by remember { mutableStateOf("") }
        var maxValueError by remember { mutableStateOf(false) }
        CircularIndicatorWithTextCentered(
            value = if (value == "") 0f else (value.toFloat()),
            maxValue = if (maxValue == "") 100f else maxValue.toFloat(),
            title = "Remaining",
            titleStyle = MaterialTheme.typography.headlineSmall.copy(color = MaterialTheme.colorScheme.primaryContainer),
            suffix = "GB",
            valueStyle = MaterialTheme.typography.headlineLarge.copy(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold),
        )
        OutlinedTextField(
            value = value,
            onValueChange = {
                if(it.isEmpty() || it.last().isDigit() || it.last() == '.') {
                    value = it
                    valueError = false
                }
                else valueError = true
            },
            label = {
                Text(
                    text = "Value"
                )
            },
            placeholder = {
                Text(
                    text = "Enter the value..."
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            isError = valueError,
            supportingText = {
                if (valueError) {
                    Text(
                        text = "Only Numbers are allowed and value can't be bigger than max value!",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
        OutlinedTextField(
            value = maxValue,
            onValueChange = {
                if(it.isEmpty() || it.last().isDigit() || it.last() == '.') {
                    maxValue = it
                    maxValueError = false
                }
                else maxValueError = true
            },
            label = {
                Text(
                    text = "Max Value"
                )
            },
            placeholder = {
                Text(
                    text = "Enter the max value..."
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            isError = maxValueError,
            supportingText = {
                if (maxValueError) {
                    Text(
                        text = "Only Numbers are allowed!",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinTheme {
        MyCircularIndicator()
    }
}*/

//**************************************************************************************************

// Navigation
class MainActivity : ComponentActivity() {

    private lateinit var navController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {
                navController = rememberNavController()
                SetupNavGraph(navController)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************

/*//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            KotlinTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunctionPreview() {
    KotlinTheme {

    }
}*/

//**************************************************************************************************