package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Chapter::class, Shloka::class, Bookmark::class, ReadingHistory::class],
    version = 2,
    exportSchema = false
)
abstract class GitaDatabase : RoomDatabase() {
    abstract fun chapterDao(): ChapterDao
    abstract fun shlokaDao(): ShlokaDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var INSTANCE: GitaDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): GitaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GitaDatabase::class.java,
                    "gita_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(GitaDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }

        suspend fun populateDatabase(database: GitaDatabase) {
            val chapterDao = database.chapterDao()
            val shlokaDao = database.shlokaDao()

            // Seed 18 Chapters
            val chapters = listOf(
                Chapter(1, "अर्जुनविषादयोग", "अर्जुन विषाद योग", 47, "कुरुक्षेत्र के युद्धक्षेत्र में दोनों सेनाओं का आमने-सामने खड़ा होना और अपने ही परिजनों को शत्रु रूप में देखकर अर्जुन का अत्यंत व्याकुल होकर युद्ध से हटने का निर्णय लेना।"),
                Chapter(2, "सांख्ययोग", "सांख्य योग", 72, "श्रीकृष्ण द्वारा अर्जुन को आत्मा के अमरत्व, निष्काम कर्मयोग का दिव्य सिद्धांत, कर्तव्य पालन का महत्व और मन की समता (स्थितप्रज्ञ) के अद्भुत लक्षणों का उपदेश।"),
                Chapter(3, "कर्मयोग", "कर्म योग", 43, "बिना किसी फल की आसक्ति या इच्छा के अपने नियत कर्तव्यों को करना ही श्रेष्ठ है। श्रीकृष्ण के अनुसार कर्म से कोई भाग नहीं सकता, बल्कि उसे प्रभु चरणों में समर्पित करना चाहिए।"),
                Chapter(4, "ज्ञानकर्मसंन्यासयोग", "ज्ञान कर्म संन्यास योग", 42, "दिव्य ज्ञान और कर्म संन्यास के बीच संतुलन। भगवान के अवतार लेने का रहस्य (यदा यदा हि...) तथा कर्म को ज्ञान की अग्नि में भस्म करने की विधि का गहन चिंतन।"),
                Chapter(5, "कर्मसंन्यासयोग", "कर्म संन्यास योग", 29, "कर्म करने और कर्म का त्याग करने का सर्वोच्च मार्ग। सच्चा संन्यासी वो है जो संसार में रहकर भी पद्म-पत्र (कमल के पत्ते) के समान सांसारिक कमियों या दुखों से अछूता रहता है।"),
                Chapter(6, "आत्मसंयमयोग", "ध्यान योग (आत्म संयम)", 47, "मन और इंद्रियों पर विजय पाने की अष्टांग और ध्यान विधि। श्रीकृष्ण द्वारा अर्जुन को चंचल मन को नियंत्रित करने के लिए अभ्यास और वैराग्य रूपी दो महान अस्त्रों का सुझाव।"),
                Chapter(7, "ज्ञानविज्ञानयोग", "ज्ञान विज्ञान योग", 30, "परमात्मा के साकार और निराकार रूपों का दिव्य ज्ञान। भगवान की परा और अपरा प्रकृति का परिचय, माया का प्रभाव और केवल अनन्य भक्ति द्वारा प्रभु को प्राप्त करने का सुगम उपाय।"),
                Chapter(8, "अक्षरब्रह्मयोग", "अक्षर ब्रह्म योग", 28, "अक्षर ब्रह्म की प्राप्ति की साधना। अंतकाल (मृत्यु के समय) ईश्वर का ध्यान करने का महत्व और जीवन चक्र से मुक्ति पाकर परम धाम को प्राप्त करने का मार्ग।"),
                Chapter(9, "राजविद्याराजगुह्ययोग", "राजविद्याराजगुह्य योग", 34, "गोपनीय ज्ञान का सर्वोच्च रहस्य। परमेश्वर की सर्वव्यापकता, भक्तों की सुरक्षा का आश्वासन (योगक्षेमं वहाम्यहम्) और प्रेमपूर्वक अर्पित की गई किसी भी वस्तु की सहर्ष स्वीकार्यता।"),
                Chapter(10, "विभूतियोग", "विभूति योग", 42, "संसार की समस्त सुंदर, शक्तिशाली और ऐश्वर्यशाली वस्तुओं में श्रीकृष्ण के ही अंश की उपस्थिति। अर्जुन की प्रार्थना पर भगवान द्वारा अपनी मुख्य-मुख्य दिव्य विभूतियों का भव्य दिग्दर्शन।"),
                Chapter(11, "विश्वरूपदर्शनयोग", "विश्वरूप दर्शन योग", 55, "सच्चे दिव्य ज्ञान की पराकाष्ठा। अर्जुन की दिव्य चक्षुओं द्वारा भगवान श्रीकृष्ण के भयानक और अनंत विराट रूप (विश्वरूप) का दर्शन, जिसमें संपूर्ण ब्रह्मांड समाया हुआ था।"),
                Chapter(12, "भक्तियोग", "भक्ति योग", 20, "सगुण (साकार) और निर्गुण (निराकार) पूजा में अंतर। उत्कृष्ट भक्ति का मार्ग एवं प्रभु के अत्यंत प्रिय भक्तों के समता, करुणा और संतोष जैसे गुणों की सुंदर व्याख्या।"),
                Chapter(13, "क्षेत्रक्षेत्रज्ञविभागयोग", "क्षेत्र-क्षेत्रज्ञ विभाग योग", 35, "यह दृश्य शरीर एक 'क्षेत्र' (कार्यक्षेत्र) है और इसके भीतर की चेतना 'क्षेत्रज्ञ' (जानने वाला/आत्मा) है। प्रकृति और पुरुष के शाश्वत भेदों का वैज्ञानिक आध्यात्मिक विवेचन।"),
                Chapter(14, "गुणत्रयविभागयोग", "गुणत्रय विभाग योग", 27, "प्रकृति के तीन मूलभूत गुणों - सत्व (पवित्रता), रज (वासना/गति) और तम (अज्ञानता) का मानव स्वभाव, आचरण और बंधन पर प्रभाव, तथा इन तीनों गुणों से ऊपर उठकर गुणातीत बनने की प्रेरणा।"),
                Chapter(15, "पुरुषोत्तमयोग", "पुरुषोत्तम योग", 20, "इस नश्वर संसार की तुलना एक उलटे अश्वत्थ (पीपल) वृक्ष से की गई है। भगवान पुरुषोत्तम को गुणातीत सर्वोच्च सत्ता के रूप में जानना ही संपूर्ण वेदों का सार और सबसे गुप्त रहस्य है।"),
                Chapter(16, "दैवासुरसम्पद्विभागयोग", "दैवासुर सम्पद् विभाग योग", 24, "मनुष्य के भीतर की दिव्य प्रवृत्तियों (अहिंसा, सत्य, करुणा) और आसुरी प्रवृत्तियों (क्रोध, दंभ, अहंकार) का अंतर। काम, क्रोध और लोभ को नर्क के तीन मुख्य द्वार ठहराते हुए सजग रहने का उपदेश।"),
                Chapter(17, "श्रद्धात्रयविभागयोग", "श्रद्धात्रय विभाग योग", 28, "मानव स्वभाव में श्रद्धा के तीन प्रकार (सात्विक, राजसिक, तामसिक)। आहार, तप, यज्ञ और दान का भी इन तीन गुणों के आधार पर सुंदर वर्गीकरण और ईश्वर नाम 'ॐ तत्सत्' का महात्म्य।"),
                Chapter(18, "मोक्षसंन्यासयोग", "मोक्ष संन्यास योग", 78, "संपूर्ण गीता जी का अनुपम और दिव्य सार। संन्यास और त्याग का अंतर, वर्णधर्म, निष्काम कर्म की सिद्धि, शरणागति की पराकाष्ठा और प्रभु का अंतिम आश्वासन (सर्वधर्मान्परित्यज्य...)।")
            )
            chapterDao.insertChapters(chapters)

            // Seed Famous Shlokas
            val shlokas = listOf(
                Shloka(
                    chapterNumber = 1,
                    shlokaNumber = 1,
                    sanskritText = "धर्मक्षेत्रे कुरुक्षेत्रे समवेता युयुत्सवः।\nमामकाः पाण्डवाश्चैव किमकुर्वत सञ्जय॥",
                    hindiTranslation = "धृतराष्ट्र बोले— हे संजय! धर्मभूमि कुरुक्षेत्र में एकत्रित, युद्ध की इच्छा वाले मेरे और पाण्डु के पुत्रों ने क्या किया?",
                    meaning = "यह श्लोक भगवद्गीता का प्रारंभिक श्लोक है, जिसमें धृतराष्ट्र संजय से कुरुक्षेत्र के युद्ध की स्थिति के बारे में पूछते हैं। वे युद्ध के मैदान को 'धर्मक्षेत्र' (धर्म की भूमि) के रूप में संदर्भित करते हैं, क्योंकि वहाँ न्याय और सत्य की स्थापना होनी थी।",
                    lifeLesson = "शारीरिक और मानसिक रूप से जब हम संघर्ष की स्थिति में होते हैं, तो विवेक रूपी 'संजय' (भीतरी साक्षी) से परामर्श करना चाहिए ताकि हम धर्म और अधर्म का अंतर समझ सकें।",
                    englishTranslation = "Dhritarashtra said: O Sanjaya, assembled on the holy field of Kurukshetra, eager to fight, what did my sons and the sons of Pandu do?",
                    englishMeaning = "This is the opening verse of the Bhagavad Gita. King Dhritarashtra asks Sanjaya, who has divine vision, what transpires on the battlefield of Kurukshetra where both armies are assembled. The ground is described as 'Dharmakshetra'—the field of righteousness.",
                    englishLifeLesson = "When facing internal conflicts or life dilemmas, look within to your inner conscience (symbolized by Sanjaya's vision) to decide on truth and righteousness."
                ),
                Shloka(
                    chapterNumber = 2,
                    shlokaNumber = 47,
                    sanskritText = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥",
                    hindiTranslation = "तुम्हारा अधिकार केवल कर्म करने पर है, उसके फलों पर कभी नहीं। तुम कर्मों के फल की इच्छा वाले मत बनो और तुम्हारी रुचि कभी अकर्म (कर्म न करने) में भी न हो।",
                    meaning = "यह गीता का सबसे प्रसिद्ध उपदेश है। श्रीकृष्ण अर्जुन को समझाते हैं कि मनुष्य का अधिकार केवल अपने नियत कर्म पर है। कर्म का फल ईश्वर के और विभिन्न सांसारिक कारणों के अधीन होता है। फल की चिंता से मुक्त होकर किया गया कर्म ही सच्चा निष्काम कर्मयोग है।",
                    lifeLesson = "वर्तमान में जीएं। परिणाम की चिंता में अपनी आज की ऊर्जा को नष्ट न करें। अपना सर्वश्रेष्ठ योगदान दें और परिणाम को ईश्वर तथा समय पर छोड़ दें।",
                    englishTranslation = "You have a right to perform your prescribed duties, but you are not entitled to the fruits of your actions. Never consider yourself to be the cause of the results of your activities, nor be attached to inaction.",
                    englishMeaning = "This is the core tenet of Karma Yoga. Lord Krishna explains that while execution of duty is under human control, the outcome is governed by many universal factors. Performing duties selflessly without worrying about the results leads to true peace and liberation.",
                    englishLifeLesson = "Live in the present moment. Focus entirely on putting in your best efforts (process) rather than stressing over the outcome (result)."
                ),
                Shloka(
                    chapterNumber = 4,
                    shlokaNumber = 7,
                    sanskritText = "यदा यदा हि धर्मस्य ग्लानिर्भवति भारत।\nअभ्युत्थानमधर्मस्य तदात्मानं सृजाम्यहम्॥",
                    hindiTranslation = "हे भारत (अर्जुन)! जब-जब धर्म की हानि होती है और अधर्म का उत्थान होता है, तब-तब मैं स्वयं को प्रकट करता हूँ (अर्थात अवतार लेता हूँ)।",
                    meaning = "श्रीकृष्ण सृष्टि के संतुलन का शाश्वत नियम बताते हैं। ब्रह्मांड में संतुलन बनाए रखने के लिए, जब बुराई और नैतिक पतन चरम पर होता, तब दिव्य और सकारात्मक शक्ति प्रत्यक्ष रूप से संसार में हस्तक्षेप करती है।",
                    lifeLesson = "संसार में चाहे कितनी भी नकारात्मकता बढ़ जाए, अंततः सत्य और धर्म की ही विजय होती है। हमें हमेशा अडिग होकर सत्कर्म और सुकर्म के मार्ग पर बढ़ते रहना चाहिए।",
                    englishTranslation = "Whenever there is a decline in righteousness, O descendant of Bharata, and a rise in unrighteousness, at that time I manifest Myself on earth.",
                    englishMeaning = "Lord Krishna explains the cosmic law of balance. Whenever moral values decompose and negativity climbs, the divine consciousness descends or manifests itself to correct the course and re-establish dharma.",
                    englishLifeLesson = "No matter how dark or challenging circumstances look, truth and goodness ultimately triumph. Hold fast to moral values and stay on the path of goodness."
                ),
                Shloka(
                    chapterNumber = 4,
                    shlokaNumber = 8,
                    sanskritText = "परित्राणाय साधूनां विनाशाय च दुष्कृताम्।\nधर्मसंस्थापनार्थाय सम्भवामि युगे युगे॥",
                    hindiTranslation = "सज्जन पुरुषों की रक्षा के लिए, दुष्टों का विनाश करने के लिए और धर्म की पुनः स्थापना करने के लिए मैं युग-युग में प्रकट होता हूँ।",
                    meaning = "पूर्व श्लोक के संदर्भ में, भगवान अपने अवतार ग्रहण करने के तीन प्रमुख दिव्य प्रयोजन बताते हैं: सदाचारी मनुष्यों की पीड़ा हरना, बुराई और अन्याय फैलाने वाले तत्वों का विनाश करना, एवं संपूर्ण समाज में नैतिक और मानवीय मूल्यों की पुनः स्थापना करना।",
                    lifeLesson = "यदि हमारा उद्देश्य निःस्वार्थ भाव से लोक-कल्याण और धर्म की रक्षा करना है, तो ईश्वरीय सहायता सदैव हमारे साथ संबल बनकर खड़ी रहती है।",
                    englishTranslation = "To protect the righteous, to annihilate the wicked, and to re-establish the principles of dharma, I appear millenium after millenium.",
                    englishMeaning = "Expanding on the purpose of incarnation, Sri Krishna mentions three reasons: protection of noble and spiritual seekers, eradication of negativity/vices, and the systemization of spiritual principles.",
                    englishLifeLesson = "If you work selflessly for the welfare of others and the protection of truth, divine grace will always protect and support you."
                ),
                Shloka(
                    chapterNumber = 18,
                    shlokaNumber = 66,
                    sanskritText = "सर्वधर्मान्परित्यज्य मामेकं शरणं व्रज।\nअहं त्वा सर्वपापेभ्यो मोक्षयिष्यामी मा शुचः॥",
                    hindiTranslation = "सभी धर्मों (सांसारिक कर्तव्यों, संशयों और मार्गों) को छोड़कर केवल मेरी शरण में आ जाओ। मैं तुम्हें सभी पापों और कष्टों से मुक्त कर दूँगा, शोक मत करो।",
                    meaning = "भगवद्गीता का यह चरम उपदेश है जो पूर्ण शरणागति के भाव को दर्शाता है। श्रीकृष्ण अर्जुन से सारी मानसिक उलझनों और संशयों से ऊपर उठकर पूर्णतः ईश्वर की कृपा और योजना पर अटूट विश्वास रखने को कहते हैं।",
                    lifeLesson = "जब जीवन के सारे रास्ते बंद दिखें, असमंजस और तनाव हम पर पूरी तरह हावी हो जाए, तो पूर्ण रूप से प्रभु के प्रति समर्पण और आस्था रखने से भीतरी परम शांति और मुक्ति का मार्ग स्वतः ही प्रशस्त हो जाता है।",
                    englishTranslation = "Abandon all varieties of dharmas and simply surrender unto Me alone. I shall liberate you from all sinful reactions; do not fear.",
                    englishMeaning = "The ultimate and most profound verse of the Gita. Sri Krishna asks Arjuna to cast aside all mental anxieties, duties, and confusion, and take absolute refuse in the supreme grace. Complete surrender dissolves ego and ushers in eternal protection.",
                    englishLifeLesson = "When you are stressed, anxious, or overwhelmed, let go of the ego, trust the master plan of the divine, and proceed with faith and peace."
                )
            )
            shlokaDao.insertShlokas(shlokas)
        }
    }

    private class GitaDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database)
                }
            }
        }
    }
}
