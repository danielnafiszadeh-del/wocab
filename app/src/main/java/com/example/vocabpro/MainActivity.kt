package com.example.vocabpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

data class Word(
    val en: String, val fa: String, val syn: String = "—",
    val ant: String = "—", val example: String = "—"
)

private val words = listOf(
    Word("improve", "بهبود دادن؛ بهتر شدن", "make better", "worsen", "I want to improve my English."),
    Word("increase", "افزایش دادن؛ زیاد شدن", "rise, grow", "decrease", "Prices may increase."),
    Word("develop", "توسعه دادن؛ پیشرفت کردن", "grow, improve", "decline", "Children develop quickly."),
    Word("make better", "بهتر کردن", "improve", "make worse", "Practice can make your skills better."),
    Word("decrease", "کاهش دادن؛ کم شدن", "reduce, lessen", "increase", "The number decreased."),
    Word("education", "آموزش؛ تحصیلات", "schooling", "—", "Education is important."),
    Word("sitting", "نشستن؛ حالت نشسته", "seated position", "standing", "Sitting for hours is tiring."),
    Word("laugh", "خندیدن؛ خنده", "giggle", "cry", "They laugh together."),
    Word("medicine", "دارو؛ پزشکی", "medication", "—", "Take your medicine."),
    Word("jogging", "آهسته دویدن", "running", "walking", "I go jogging every morning."),
    Word("hang out", "وقت گذراندن", "spend time", "—", "We hang out after school."),
    Word("junk food", "غذای ناسالم؛ هله‌هوله", "fast food", "healthy food", "Junk food is not healthy."),
    Word("mountain", "کوه", "mount", "valley", "They climbed the mountain."),
    Word("surfing", "موج‌سواری؛ وب‌گردی", "—", "—", "I enjoy surfing the internet."),
    Word("climbed", "بالا رفت؛ صعود کرد", "went up", "descended", "She climbed the hill."),
    Word("fish", "ماهی", "—", "—", "Fish can swim."),
    Word("chicken", "مرغ؛ جوجه", "—", "—", "We had chicken for dinner."),
    Word("shy", "خجالتی", "bashful", "confident", "He is shy around strangers."),
    Word("never", "هرگز", "not ever", "always", "I never smoke."),
    Word("at all", "اصلاً؛ به‌هیچ‌وجه", "in the least", "—", "I don't like it at all."),
    Word("always", "همیشه", "all the time", "never", "She always studies."),
    Word("rarely", "به‌ندرت", "seldom", "often", "He rarely eats sweets."),
    Word("sometimes", "گاهی", "occasionally", "never", "Sometimes I walk to school."),
    Word("often", "اغلب", "frequently", "rarely", "We often play football."),
    Word("usually", "معمولاً", "normally", "rarely", "I usually wake up early."),
    Word("rare", "کمیاب؛ نادر", "uncommon", "common", "This bird is rare."),
    Word("raw", "خام", "uncooked", "cooked", "Do not eat raw chicken."),
    Word("row", "ردیف؛ صف", "line", "—", "Sit in the front row."),
    Word("sick", "بیمار", "ill", "healthy", "I feel sick today."),
    Word("patient", "بیمار؛ صبور", "—", "impatient", "The patient needs rest."),
    Word("ill", "بیمار", "sick", "well", "She is ill today."),
    Word("I see", "متوجه شدم؛ فهمیدم", "I understand", "—", "I see what you mean."),
    Word("I say", "من می‌گویم", "—", "—", "I say hello."),
    Word("different", "متفاوت", "various, unlike", "similar", "We have different ideas."),
    Word("various", "گوناگون؛ متنوع", "different, diverse", "same", "There are various choices."),
    Word("see", "دیدن", "look at", "—", "I can see the sea."),
    Word("meet", "ملاقات کردن؛ دیدار کردن", "see, encounter", "—", "Let's meet tomorrow."),
    Word("free time", "اوقات فراغت", "spare time, leisure time", "work time", "I read in my free time."),
    Word("spare time", "اوقات فراغت", "free time, leisure time", "work time", "What do you do in your spare time?"),
    Word("sport", "ورزش", "physical activity", "—", "My favorite sport is tennis."),
    Word("sports", "ورزش‌ها", "sporting activities", "—", "I like outdoor sports."),
    Word("running", "دویدن", "jogging", "walking", "Running is good exercise."),
    Word("sprinting", "با سرعت زیاد دویدن", "racing", "walking", "Sprinting is very fast running."),
    Word("spend time", "وقت گذراندن", "hang out", "—", "I spend time with my family."),
    Word("couch potato", "فرد تنبل و کم‌تحرک", "inactive person", "active person", "Don't be a couch potato."),
    Word("gain weight", "وزن اضافه کردن؛ چاق شدن", "put on weight", "lose weight", "He wants to gain weight."),
    Word("depressed", "افسرده", "very sad", "cheerful", "She felt depressed."),
    Word("sad", "غمگین", "unhappy", "happy", "He looks sad."),
    Word("upset", "ناراحت؛ آشفته", "unhappy", "calm, pleased", "I was upset about the news."),
    Word("you won", "تو برنده شدی", "you were victorious", "you lost", "You won the game."),
    Word("fat", "چاق", "overweight", "thin", "The cat is fat."),
    Word("thin", "لاغر؛ باریک", "slim", "fat", "He is tall and thin."),
    Word("prefer", "ترجیح دادن", "would rather", "—", "I prefer tea to coffee."),
    Word("I guess", "حدس می‌زنم؛ فکر می‌کنم", "I think", "—", "I guess you're right."),
    Word("exercise", "ورزش؛ تمرین", "workout, practice", "—", "I exercise every day."),
    Word("a bit", "کمی؛ اندکی", "a little, slightly", "a lot", "I'm a bit tired."),
    Word("a little", "کمی؛ اندکی", "a bit, slightly", "a lot", "Wait a little.")
)

private val bg = Color(0xFF0B1020)
private val panel = Color(0xFF171F35)
private val mint = Color(0xFF69E0C0)
private val muted = Color(0xFF9BA8C5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VocabProApp() }
    }
}

@Composable
fun VocabProApp() {
    var index by remember { mutableIntStateOf(0) }
    var revealed by remember { mutableStateOf(false) }
    var known by remember { mutableIntStateOf(0) }
    var unknown by remember { mutableIntStateOf(0) }
    var mode by remember { mutableStateOf("cards") }
    var quizAnswer by remember { mutableStateOf<String?>(null) }
    var quizOptions by remember { mutableStateOf(listOf<String>()) }
    var quizWord by remember { mutableStateOf(words[0]) }

    fun next() {
        index = (index + 1) % words.size
        revealed = false
    }
    fun newQuiz() {
        quizWord = words[Random.nextInt(words.size)]
        val distractors = words.filter { it.fa != quizWord.fa }.shuffled().take(3).map { it.fa }
        quizOptions = (distractors + quizWord.fa).shuffled()
        quizAnswer = null
    }

    LaunchedEffect(mode) { if (mode == "quiz") newQuiz() }

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = mint, onPrimary = bg,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF111A31), bg)))
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("VOCABPRO", color = mint, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("یادگیری هوشمند لغات", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = panel, shape = RoundedCornerShape(14.dp)) {
                    Text("${index + 1} / ${words.size}", modifier = Modifier.padding(12.dp), color = mint, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(22.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModeButton("فلش‌کارت", mode == "cards", Modifier.weight(1f)) { mode = "cards" }
                ModeButton("آزمون معنی", mode == "quiz", Modifier.weight(1f)) { mode = "quiz" }
            }
            Spacer(Modifier.height(18.dp))
            if (mode == "cards") {
                val word = words[index]
                Surface(
                    modifier = Modifier.fillMaxWidth().weight(1f).animateContentSize(),
                    shape = RoundedCornerShape(28.dp), color = panel,
                    tonalElevation = 6.dp
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(if (revealed) "ANSWER & WORD FAMILY" else "ENGLISH WORD",
                            color = mint, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(22.dp))
                        Text(word.en, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(20.dp))
                        if (!revealed) {
                            Text("معنی کلمه را در ذهنت حدس بزن", color = muted, fontSize = 15.sp)
                            Spacer(Modifier.height(28.dp))
                            Button(onClick = { revealed = true }, colors = ButtonDefaults.buttonColors(containerColor = mint)) {
                                Text("نمایش معنی، مترادف و متضاد", color = bg, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            HorizontalDivider(color = Color(0xFF303B55))
                            Spacer(Modifier.height(14.dp))
                            InfoLine("معنی", word.fa)
                            InfoLine("مترادف", word.syn)
                            InfoLine("متضاد", word.ant)
                            InfoLine("مثال", word.example)
                            Spacer(Modifier.height(8.dp))
                            Text("تلفظ: برای شنیدن تلفظ، از قابلیت بلندخوانی گوشی استفاده کن.", color = muted, fontSize = 11.sp, textAlign = TextAlign.Center)
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                if (revealed) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = { unknown++; next() }, modifier = Modifier.weight(1f)) {
                            Text("بلد نبودم ✕", color = Color(0xFFFF8D9B))
                        }
                        Button(onClick = { known++; next() }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = mint)) {
                            Text("بلدم ✓", color = bg, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    OutlinedButton(onClick = { next() }, modifier = Modifier.fillMaxWidth()) {
                        Text("رد کردن و رفتن به بعدی", color = Color.White)
                    }
                }
            } else {
                Surface(Modifier.fillMaxWidth().weight(1f), shape = RoundedCornerShape(28.dp), color = panel) {
                    Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text("معنی این کلمه چیست؟", color = mint, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(24.dp))
                        Text(quizWord.en, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(24.dp))
                        quizOptions.forEach { option ->
                            val selected = quizAnswer == option
                            val correct = option == quizWord.fa
                            Button(
                                onClick = { if (quizAnswer == null) quizAnswer = option },
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (quizAnswer != null && correct) Color(0xFF245E50) else if (selected) Color(0xFF633444) else Color(0xFF27314B)
                                )
                            ) { Text(option, color = Color.White, textAlign = TextAlign.Center) }
                        }
                        if (quizAnswer != null) {
                            Spacer(Modifier.height(12.dp))
                            Text(if (quizAnswer == quizWord.fa) "آفرین! پاسخ درست بود 🎉" else "پاسخ درست: ${quizWord.fa}",
                                color = mint, fontWeight = FontWeight.Bold)
                            TextButton(onClick = { newQuiz() }) { Text("سؤال بعدی", color = mint) }
                        }
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Stat("بلدم", known, mint)
                Stat("مرور دوباره", unknown, Color(0xFFFF8D9B))
                Stat("کل لغات", words.size, Color.White)
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun ModeButton(label: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = if (selected) mint else panel)) {
        Text(label, color = if (selected) bg else Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun InfoLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.Top) {
        Text("$label: ", color = mint, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(value, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
    }
}

@Composable
fun Stat(label: String, value: Int, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value.toString(), color = color, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text(label, color = muted, fontSize = 11.sp)
    }
}
