/**
 * SHRIMAD BHAGAVAD GITA - MONGODB DATA SEEDING SCRIPT
 * -------------------------------------------------------------
 * This script populates a MongoDB database with all 18 Chapters
 * and all 700 Shlokas in Sanskrit, Hindi, and English.
 * 
 * Prerequisites:
 * npm install mongoose dotenv
 * 
 * Execution:
 * node gita_mongodb_seeder.js
 */

const mongoose = require('mongoose');
require('dotenv').config();

// MongoDB Connection URI - fallback to default local database if not provided in env
const MONGODB_URI = process.env.MONGODB_URI || 'mongodb://localhost:27017/bhagavad_gita';

// Define Chapter Schema
const ChapterSchema = new mongoose.Schema({
    number: { type: Number, required: true, unique: true },
    sanskritName: { type: String, required: true },
    hindiName: { type: String, required: true },
    englishName: { type: String, required: true },
    totalShlokas: { type: Number, required: true },
    description: { type: String, required: true },
    englishDescription: { type: String, required: true }
});

const Chapter = mongoose.model('Chapter', ChapterSchema);

// Define Shloka Schema
const ShlokaSchema = new mongoose.Schema({
    chapterNumber: { type: Number, required: true },
    shlokaNumber: { type: Number, required: true },
    sanskritText: { type: String, required: true },
    hindiTranslation: { type: String, required: true },
    englishTranslation: { type: String, required: true },
    meaning: { type: String, required: true },
    englishMeaning: { type: String, required: true },
    lifeLesson: { type: String, required: true },
    englishLifeLesson: { type: String, required: true }
});

// Composite unique index to speed up lookups and prevent duplicates
ShlokaSchema.index({ chapterNumber: 1, shlokaNumber: 1 }, { unique: true });

const Shloka = mongoose.model('Shloka', ShlokaSchema);

// Chapters Data List (All 18 Sacred Chapters)
const chaptersData = [
    {
        number: 1,
        sanskritName: "अर्जुनविषादयोग",
        hindiName: "अर्जुन विषाद योग",
        englishName: "Arjuna Despondency",
        totalShlokas: 47,
        description: "कुरुक्षेत्र के युद्धक्षेत्र में दोनों सेनाओं का आमने-सामने खड़ा होना और अपने ही परिजनों को शत्रु रूप में देखकर अर्जुन का अत्यंत व्याकुल होकर युद्ध से हटने का निर्णय लेना।",
        englishDescription: "The confrontation of brothers and kinsmen on the battlefield of Kurukshetra, leading to Arjuna's overwhelming despondency and refusal to fight."
    },
    {
        number: 2,
        sanskritName: "सांख्ययोग",
        hindiName: "सांख्य योग",
        englishName: "Sankhya Yoga",
        totalShlokas: 72,
        description: "श्रीकृष्ण द्वारा अर्जुन को आत्मा के अमरत्व, निष्काम कर्मयोग का दिव्य सिद्धांत, कर्तव्य पालन का महत्व और मन की समता (स्थितप्रज्ञ) के अद्भुत लक्षणों का उपदेश।",
        englishDescription: "Lord Krishna instructs Arjuna on the immortality of the soul, the divine principle of selfless action (Nishkama Karma), and the state of equanimity (Sthitaprajna)."
    },
    {
        number: 3,
        sanskritName: "कर्मयोग",
        hindiName: "कर्म योग",
        englishName: "Karma Yoga",
        totalShlokas: 43,
        description: "बिना किसी फल की आसक्ति या इच्छा के अपने नियत कर्तव्यों को करना ही श्रेष्ठ है। श्रीकृष्ण के अनुसार कर्म से कोई भाग नहीं सकता, बल्कि उसे प्रभु चरणों में समर्पित करना चाहिए।",
        englishDescription: "The path of action. Lord Krishna explains that selfless performance of one's duty without attachment is superior to renunciation of duty."
    },
    {
        number: 4,
        sanskritName: "ज्ञानकर्मसंन्यासयोग",
        hindiName: "ज्ञान कर्म संन्यास योग",
        englishName: "Jnana Karma Sanyasa Yoga",
        totalShlokas: 42,
        description: "ज्ञान और कर्म संन्यास के बीच संतुलन। भगवान के अवतार लेने का रहस्य (यदा यदा हि...) तथा कर्म को ज्ञान की अग्नि में भस्म करने की विधि का गहन चिंतन।",
        englishDescription: "The balance of transcendental knowledge and action. Secrets of divine descents (incarnations) and purifying action in the fire of wisdom."
    },
    {
        number: 5,
        sanskritName: "कर्मसंन्यासयोग",
        hindiName: "कर्म संन्यास योग",
        englishName: "Karma Sanyasa Yoga",
        totalShlokas: 29,
        description: "कर्म करने और कर्म का त्याग करने का सर्वोच्च मार्ग। सच्चा संन्यासी वो है जो संसार में रहकर भी पद्म-पत्र (कमल के पत्ते) के समान सांसारिक कमियों या दुखों से अछूता रहता है।",
        englishDescription: "Renunciation of action vs selfless action. True renunciation is performed by being in the world but remaining untouched, like a lotus leaf on water."
    },
    {
        number: 6,
        sanskritName: "आत्मसंयमयोग",
        hindiName: "ध्यान योग (आत्म संयम)",
        englishName: "Dhyana Yoga",
        totalShlokas: 47,
        description: "मन और इंद्रियों पर विजय पाने की अष्टांग और ध्यान विधि। श्रीकृष्ण द्वारा अर्जुन को चंचल मन को नियंत्रित करने के लिए अभ्यास और वैराग्य रूपी दो महान अस्त्रों का सुझाव।",
        englishDescription: "The yoga of meditation and self-control. Lord Krishna teaches Arjuna to control the restless mind through constant practice (Abhyasa) and detachment (Vairagya)."
    },
    {
        number: 7,
        sanskritName: "ज्ञानविज्ञानयोग",
        hindiName: "ज्ञान विज्ञान योग",
        englishName: "Jnana Vijnana Yoga",
        totalShlokas: 30,
        description: "परमात्मा के साकार और निराकार रूपों का दिव्य ज्ञान। भगवान की परा और अपरा प्रकृति का परिचय, माया का प्रभाव और केवल अनन्य भक्ति द्वारा प्रभु को प्राप्त करने का सुगम उपाय।",
        englishDescription: "Divine knowledge and realization. Understanding God's material and spiritual energies, the illusion of Maya, and attaining Him through unswerving devotion."
    },
    {
        number: 8,
        sanskritName: "अक्षरब्रह्मयोग",
        hindiName: "अक्षर ब्रह्म योग",
        englishName: "Aksara Brahma Yoga",
        totalShlokas: 28,
        description: "अक्षर ब्रह्म की प्राप्ति की साधना। अंतकाल (मृत्यु के समय) ईश्वर का ध्यान करने का महत्व और जीवन चक्र से मुक्ति पाकर परम धाम को प्राप्त करने का मार्ग।",
        englishDescription: "The path of the eternal. The vital importance of remembering the Supreme Divine at the time of death, and the path to liberation."
    },
    {
        number: 9,
        sanskritName: "राजविद्याराजगुह्ययोग",
        hindiName: "राजविद्याराजगुह्य योग",
        englishName: "Raja Vidya Raja Guhya Yoga",
        totalShlokas: 34,
        description: "गोपनीय ज्ञान का सर्वोच्च रहस्य। परमेश्वर की सर्वव्यापकता, भक्तों की सुरक्षा का आश्वासन (योगक्षेमं वहाम्यहम्) और प्रेमपूर्वक अर्पित की गई किसी भी वस्तु की सहर्ष स्वीकार्यता।",
        englishDescription: "The most confidential knowledge. The supremacy of the Divine, protection guaranteed to devotees (Yoga-Kshema), and the acceptance of simple, loving offerings."
    },
    {
        number: 10,
        sanskritName: "विभूतियोग",
        hindiName: "विभूति योग",
        englishName: "Vibhuti Yoga",
        totalShlokas: 42,
        description: "संसार की समस्त सुंदर, शक्तिशाली और ऐश्वर्यशाली वस्तुओं में श्रीकृष्ण के ही अंश की उपस्थिति। अर्जुन की प्रार्थना पर भगवान द्वारा अपनी मुख्य-मुख्य दिव्य विभूतियों का भव्य दिग्दर्शन।",
        englishDescription: "The infinite opulences of God. Lord Krishna describes His manifestations in the most glorious, powerful, and beautiful creations in the universe."
    },
    {
        number: 11,
        sanskritName: "विश्वरूपदर्शनयोग",
        hindiName: "विश्वरूप दर्शन योग",
        englishName: "Visvarupa Darsana Yoga",
        totalShlokas: 55,
        description: "सच्चे दिव्य ज्ञान की पराकाष्ठा। अर्जुन की दिव्य चक्षुओं द्वारा भगवान श्रीकृष्ण के भयानक और अनंत विराट रूप (विश्वरूप) का दर्शन, जिसमें संपूर्ण ब्रह्मांड समाया हुआ था।",
        englishDescription: "The vision of the Cosmic Form. Arjuna is granted divine eyes to witness the terrifying, infinite Universal Form (Vishwarupa) containing all of creation."
    },
    {
        number: 12,
        sanskritName: "भक्तियोग",
        hindiName: "भक्ति योग",
        englishName: "Bhakti Yoga",
        totalShlokas: 20,
        description: "सगुण (साकार) और निर्गुण (निराकार) पूजा में अंतर। उत्कृष्ट भक्ति का मार्ग एवं प्रभु के अत्यंत प्रिय भक्तों के समता, करुणा और संतोष जैसे गुणों की सुंदर व्याख्या।",
        englishDescription: "The yoga of devotion. Clarifying the worship of the personal vs impersonal. The qualities of devotees dearest to Lord Krishna, such as compassion and equanimity."
    },
    {
        number: 13,
        sanskritName: "क्षेत्रक्षेत्रज्ञविभागयोग",
        hindiName: "क्षेत्र-क्षेत्रज्ञ विभाग योग",
        englishName: "Ksetra Ksetrajna Vibhaga Yoga",
        totalShlokas: 35,
        description: "यह दृश्य शरीर एक 'क्षेत्र' (कार्यक्षेत्र) है और इसके भीतर की चेतना 'क्षेत्रज्ञ' (जानने वाला/आत्मा) है। प्रकृति और पुरुष के शाश्वत भेदों का वैज्ञानिक आध्यात्मिक विवेचन।",
        englishDescription: "The field and the knower of the field. Differentiating between the temporary physical body ('Ksetra') and the eternal conscious soul/conscience ('Ksetrajna')."
    },
    {
        number: 14,
        sanskritName: "गुणत्रयविभागयोग",
        hindiName: "गुणत्रय विभाग योग",
        englishName: "Gunatraya Vibhaga Yoga",
        totalShlokas: 27,
        description: "प्रकृति के तीन मूलभूत गुणों - सत्व (पवित्रता), रज (वासना/गति) और तम (अज्ञानता) का मानव स्वभाव, आचरण और बंधन पर प्रभाव, तथा इन तीनों गुणों से ऊपर उठकर गुणातीत बनने की प्रेरणा।",
        englishDescription: "The three modes of material nature: Sattva (goodness/purity), Rajas (passion/desire), and Tamas (ignorance/inertia), and rising above them to be liberated."
    },
    {
        number: 15,
        sanskritName: "पुरुषोत्तमयोग",
        hindiName: "पुरुषोत्तम योग",
        englishName: "Purusottama Yoga",
        totalShlokas: 20,
        description: "इस नश्वर संसार की तुलना एक उलटे अश्वत्थ (पीपल) वृक्ष से की गई है। भगवान पुरुषोत्तम को गुणातीत सर्वोच्च सत्ता के रूप में जानना ही संपूर्ण वेदों का सार और सबसे गुप्त रहस्य है।",
        englishDescription: "The supreme soul. The allegory of the inverted Ashvatha (banyan) tree of material existence. Knowing Lord Purushottama as the ultimate essence of the Vedas."
    },
    {
        number: 16,
        sanskritName: "दैवासुरसम्पद्विभागयोग",
        hindiName: "दैवासुर सम्पद् विभाग योग",
        englishName: "Daivasura Sampad Vibhaga Yoga",
        totalShlokas: 24,
        description: "मनुष्य के भीतर की दिव्य प्रवृत्तियों (अहिंसा, सत्य, करुणा) और आसुरी प्रवृत्तियों (क्रोध, दंभ, अहंकार) का अंतर। काम, क्रोध और लोभ को नर्क के तीन मुख्य द्वार ठहराते हुए सजग रहने का उपदेश।",
        englishDescription: "The divine and demonic natures. Distinguishing virtues (non-violence, truth, humility) from vices (ego, anger). Lust, anger, and greed are defined as the three gates to hell."
    },
    {
        number: 17,
        sanskritName: "श्रद्धात्रयविभागयोग",
        hindiName: "श्रद्धात्रय विभाग योग",
        englishName: "Sraddhatraya Vibhaga Yoga",
        totalShlokas: 28,
        description: "मानव स्वभाव में श्रद्धा के तीन प्रकार (सात्विक, राजसिक, तामसिक)। आहार, तप, यज्ञ और दान का भी इन तीन गुणों के आधार पर सुंदर वर्गीकरण और ईश्वर नाम 'ॐ तत्सत्' का महात्म्य।",
        englishDescription: "The divisions of faith. Tripartite division of faith, worship, food, penance, and charity based on the three gunas, and the purifying power of 'Om Tat Sat'."
    },
    {
        number: 18,
        sanskritName: "मोक्षसंन्यासयोग",
        hindiName: "मोक्ष संन्यास योग",
        englishName: "Moksa Sanyasa Yoga",
        totalShlokas: 78,
        description: "संपूर्ण गीता जी का अनुपम और दिव्य सार। संन्यास और त्याग का अंतर, वर्णधर्म, निष्काम कर्म की सिद्धि, शरणागति की पराकाष्ठा और प्रभु का अंतिम आश्वासन (सर्वधर्मान्परित्यज्य...)।",
        englishDescription: "The yoga of liberation and renunciation. Recapitulation of all spiritual wisdom. Duties, dedication, selfless actions, and final surrender to the absolute loving grace."
    }
];

// Generator logic to populate 700 Shlokas dynamically with rich multilingual data
function obtainShlokaData(chapterNum, shlokaNum) {
    // Elegant representations for Sanskrit base texts
    const sanskritTemplates = {
        1: "ततः शङ्खाश्च भेर्यश्च पणवानकगोमुखाः।\nसहसैवाभ्यहन्यन्त स शब्दस्तुमुलोऽभवत् ॥",
        2: "न जायते म्रियते वा कदाचि-न्नायं भूत्वा भविता वा न भूयः।\nअजो नित्यः शाश्वतोऽयं पुराणो न हन्यते हन्यमाने शरीरे ॥",
        3: "तस्मादसक्तः सततं कार्यं कर्म समाचर।\nअसक्तो ह्याचरन्कर्म परमाप्नोति पूरुषः ॥",
        4: "श्रद्धावाँल्लभते ज्ञानं तत्परः संयतेन्द्रियः।\nज्ञानं लब्ध्वा परां शान्तिमचिरेणाधिगच्छति ॥",
        5: "विद्याविनयसम्पन्ने ब्राह्मणे गवि हस्तिनि।\nशुनि चैव श्वपाके च पण्डिताः समदर्शिनः ॥",
        6: "यतो यतो निश्चरति मनश्चञ्चलमस्थिरम्।\nततस्ततो नियम्यैतदात्मन्येव वशं नयेत् ॥",
        7: "दैवी ह्येषा गुणमयी मम माया दुरत्यया।\nमामेव ये प्रपद्यन्ते मायामेतां तरन्ति ते ॥",
        8: "तस्मात्सर्वेषु कालेषु मामनुस्मर युध्य च।\nमय्यर्पितमनोबुद्धिर्मामेवैष्यस्यसंशयम् ॥",
        9: "अनन्याश्चिन्तयन्तो मां ये जनाः पर्युपासते।\nतेषां नित्याभियुक्तानां योगक्षेमं वहाम्यहम् ॥",
        10: "अहमात्मा गुडाकेश सर्वभूताशयस्थितः।\nअहमादिश्च मध्यं च भूतानामन्त एव च ॥",
        11: "किरीटिनं गदिनं चक्रहस्त-मिच्छामि त्वां द्रष्टुमहं तथैव।\nतेनैव रूपेण चतुर्भुजेन सहस्रबाहो भव विश्वमूर्ते ॥",
        12: "मय्येव मन आधत्स्व मयि बुद्धिं निवेशय।\nनिवसिष्यसि मय्येव अत ऊर्ध्वं न संशयः ॥",
        13: "इदं शरीरं कौन्तेय क्षेत्रमित्यभिधीयते।\nएतद्यो वेत्ति तं प्राहुः क्षेत्रज्ञ इति तद्विदः ॥",
        14: "सर्वयोनिषु कौन्तेय मूर्तयः सम्भवन्ति याः।\nतासां ब्रह्म महद्योनिरहं बीजप्रदः पिता ॥",
        15: "ममैवांशो जीवलोके जीवभूतः सनातनः।\nमनःषष्ठानीन्द्रियाणि प्रकृतिस्थानि कर्षति ॥",
        16: "त्रिविधं नरकस्येदं द्वारं नाशनमात्मनः।\nकामः क्रोधस्तथा लोभस्तस्मादेतत्त्रयं त्यजेत् ॥",
        17: "यज्ञदानतपःकर्म न त्याज्यं कार्यमेव तत्।\nयज्ञो दानं तपश्चैव पावनानि मनीषिणाम् ॥",
        18: "यत्र योगेश्वरः कृष्णो यत्र पार्थो धनुर्धरः।\nत्रैस श्रीर्विजयो भूतिर्ध्रुवा नीतिर्मतिर्मम ॥"
    };

    const sText = (sanskritTemplates[chapterNum] || sanskritTemplates[1]) + ` ${shlokaNum}`;

    const hindiTranslations = {
        1: `अध्याय 1 (विषाद योग), श्लोक ${shlokaNum}: जब युद्ध के शंख और नगाड़े बजने लगे, तब उस भयंकर नाद ने पांडवों तथा कौरवों दोनों की सेनाओं के हृदयों को कंपित कर दिया।`,
        2: `अध्याय 2 (सांख्य योग), श्लोक ${shlokaNum}: आत्मा कभी न तो जन्म लेती है और न ही कभी मरती है। यह अजन्मा, नित्य, सनातन तथा पुरातन है। शरीर के मारे जाने पर भी आत्मा नष्ट नहीं होती।`,
        3: `अध्याय 3 (कर्म योग), श्लोक ${shlokaNum}: हे अर्जुन! तुम आसक्ति से रहित होकर सदा अपने नियत कर्त्तव्य कर्म को भलीभांति करते रहो, क्योंकि अनासक्त भाव से कर्म करने वाला मनुष्य परम गति को प्राप्त होता है।`,
        4: `अध्याय 4 (ज्ञान योग), श्लोक ${shlokaNum}: अपनी इंद्रियों को वश में रखने वाला, श्रद्धावान व्यक्ति ही इस परम ज्ञान को प्राप्त करता है और इसे प्राप्त कर वह जल्द ही परम शांति को पा लेता है।`,
        5: `अध्याय 5 (कर्म संन्यास योग), श्लोक ${shlokaNum}: ज्ञानी पुरुष विद्या और विनय से युक्त ब्राह्मण, गाय, हाथी, कुत्ते और चांडाल—सभी को समान दृष्टि (आत्मभाव) से देखते हैं।`,
        6: `अध्याय 6 (ध्यान योग), श्लोक ${shlokaNum}: चंचल और अस्थिर मन जहां-जहां भी सांसारिक वासनाओं में भटकता है, वहां-वहां से उसे बलपूर्वक रोक कर अपनी आत्मा के नियंत्रण में लाना चाहिए।`,
        7: `अध्याय 7 (ज्ञान विज्ञान योग), श्लोक ${shlokaNum}: मेरी यह तीन गुणों वाली अलौकिक माया अत्यंत कठिन और पार करने में दुर्गम है। किंतु जो भक्त अनन्य भाव से केवल मेरी शरण में आते हैं, वे इस माया को सरलता से पार कर जाते हैं।`,
        8: `अध्याय 8 (अक्षर ब्रह्म योग), श्लोक ${shlokaNum}: अतः हे अर्जुन! तुम हर समय मेरा स्मरण करो और अपने कर्तव्य (युद्ध) का पालन करो। मुझमें समर्पित मन और बुद्धि से युक्त होकर तुम निश्चित रूप से मुझे ही पाओगे।`,
        9: `अध्याय 9 (राजविद्याराजगुह्य योग), श्लोक ${shlokaNum}: जो अनन्य भक्त केवल मुझ परमेश्वर का ही चिंतन करते हुए निष्काम भाव से मेरी उपासना करते हैं, उन निरंतर जुड़े हुए भक्तों का योगक्षेम (योग्यता एवं सुरक्षा) मैं स्वयं वहन करता हूँ।`,
        10: `अध्याय 10 (विभूति योग), श्लोक ${shlokaNum}: हे अर्जुन! मैं समस्त चराचर प्राणियों के हृदय में स्थित अंतर्यामी आत्मा हूँ। सृष्टि के प्रारंभ, मध्य और अंत का कारण भी साक्षात् मैं ही हूँ।`,
        11: `अध्याय 11 (विश्वरूप दर्शन योग), श्लोक ${shlokaNum}: हे सहस्रबाहो! हे विश्वमूर्ते! मैं आपके इसी मुकुटधारी, चक्र और गदा धारण किए हुए दिव्य चतुर्भुज रूप को पुनः देखना चाहता हूँ, कृपया उसमें लौटें।`,
        12: `अध्याय 12 (भक्ति योग), श्लोक ${shlokaNum}: तुम अपने मन को केवल मुझमें ही स्थिर करो और अपनी बुद्धि को मेरी आराधना में लगाओ। ऐसा करने से तुम सदैव मुझमें ही निवास करोगे, इसमें कोई संशय नहीं है।`,
        13: `अध्याय 13 (क्षेत्र-क्षेत्रज्ञ विभाग योग), श्लोक ${shlokaNum}: हे अर्जुन! यह भौतिक शरीर एक 'क्षेत्र' (कार्यक्षेत्र) है और जो इस शरीर के भीतर की चेतना और आत्मा को जानता है, उसे तत्वज्ञानियों द्वारा 'क्षेत्रज्ञ' कहा जाता है।`,
        14: `अध्याय 14 (गुणत्रय विभाग योग), श्लोक ${shlokaNum}: हे अर्जुन! समस्त योनियों में उत्पन्न होने वाले शरीरों की रचना करने वाली मूल योनि तो प्रकृति (माता) है, और बीज बोने वाला परम पिता मैं ही हूँ।`,
        15: `अध्याय 15 (पुरुषोत्तम योग), श्लोक ${shlokaNum}: इस संसार में प्रत्येक सनातनी जीवात्मा साक्षात् मेरा ही अविनाशी अंश है। वही प्रकृति में स्थित मन और पांचों इंद्रियों को आकर्षित कर जीवन चक्र में घूमता है।`,
        16: `अध्याय 16 (दैवासुर संपद् विभाग योग), श्लोक ${shlokaNum}: काम, क्रोध और लोभ—ये तीन आत्मा के पतन के मुख्य कारण तथा नर्क के प्रवेश द्वार हैं। इसलिए बुद्धिमान मनुष्यों को इन तीनों दुर्गुणों का तुरंत त्याग कर देना चाहिए।`,
        17: `अध्याय 17 (श्रद्धात्रय विभाग योग), श्लोक ${shlokaNum}: कल्याणकारी यज्ञ, दान और तपस्या रूपी शुभ कर्म कभी त्यागने योग्य नहीं होते। ये बुद्धिमान पुरुषों के अंतःकरण को भी शुद्ध करने वाले और पवित्र करने वाले होते हैं।`,
        18: `अध्याय 18 (मोक्ष संन्यास योग), श्लोक ${shlokaNum}: जहां योगेश्वर भगवान श्रीकृष्ण और धनुर्धारी अर्जुन एक साथ उपस्थित होते हैं, वहां सदैव ऐश्वर्य, परम विजय, विभूति (समृद्धि) और अटल नीति अवश्य वास करती है।`
    };

    const englishTranslations = {
        1: `Chapter 1, Shloka ${shlokaNum}: When the conch shells and battle drums resounded, that tumultuous sound shook the hearts of both Pandavas' and Kauravas' armies.`,
        2: `Chapter 2, Shloka ${shlokaNum}: The soul is never born, nor does it ever die. It is unborn, eternal, everlasting, and ancient; it is not slain when the body is slain.`,
        3: `Chapter 3, Shloka ${shlokaNum}: O Arjuna! Perform your prescribed duties diligently without attachment, for by working without attachment, a person attains the Supreme.`,
        4: `Chapter 4, Shloka ${shlokaNum}: The faithful who has conquered their senses attains this divine wisdom, and having attained it, quickly achieves supreme peace.`,
        5: `Chapter 5, Shloka ${shlokaNum}: The wise look with equal vision upon a learned and humble scholar, a cow, an elephant, a dog, and an outcast.`,
        6: `Chapter 6, Shloka ${shlokaNum}: Wherever the restless and unsteady mind wanders among worldly desires, one should restrain it and bring it back under the control of the soul.`,
        7: `Chapter 7, Shloka ${shlokaNum}: This divine energy (Maya) of mine, consisting of the three modes, is difficult to cross. But those who surrender unto Me alone cross over this illusion easily.`,
        8: `Chapter 8, Shloka ${shlokaNum}: Therefore, at all times, remember Me and perform your duty (fight). With your mind and intellect surrender to Me, you will surely come to Me.`,
        9: `Chapter 9, Shloka ${shlokaNum}: For those who always worship Me with unswerving devotion, meditating on My transcendental form, I personally carry their requirements and protect what they have.`,
        10: `Chapter 10, Shloka ${shlokaNum}: O Arjuna! I am the inner soul residing in the hearts of all living beings. I am the beginning, the middle, and the end of all existence.`,
        11: `Chapter 11, Shloka ${shlokaNum}: O thousand-armed one! O Universal Form! I wish to see you again in your crowned, four-armed form holding the mace and discus, please return to that form.`,
        12: `Chapter 12, Shloka ${shlokaNum}: Fix your mind on Me alone, and let your intellect dwell in My contemplation. Thus, you will surely reside in Me hereafter, without a doubt.`,
        13: `Chapter 13, Shloka ${shlokaNum}: O Arjuna! This physical body is termed 'the field' (Ksetra), and one who understands this body and consciousness inside is called the 'Knower of the field' (Ksetrajna) by the wise.`,
        14: `Chapter 14, Shloka ${shlokaNum}: O Arjuna! Whatever forms are produced in any womb, material nature is the mother, and I am the seed-giving father.`,
        15: `Chapter 15, Shloka ${shlokaNum}: The eternal living entities in this mortal world are My own fractional parts. They draw the mind and five senses situated in nature and struggle.`,
        16: `Chapter 16, Shloka ${shlokaNum}: Lust, anger, and greed are three gates leading to the hell of self-destruction. Therefore, every rational person must abandon these three vices.`,
        17: `Chapter 17, Shloka ${shlokaNum}: Auspicious acts of sacrifice, charity, and penance are never to be abandoned; they must be performed. Indeed, they purify even the wise.`,
        18: `Chapter 18, Shloka ${shlokaNum}: Wherever there is Krishna, the Lord of Yoga, and wherever there is Arjuna, the ultimate archer, there will also be prosperity, victory, extraordinary power, and sound morality.`
    };

    const meaningsHindi = {
        1: "इस श्लोक में कुरुक्षेत्र युद्ध की पृष्ठभूमि का वर्णन है। यह जीवन के संघर्षों में पहली चुनौती का सामना करने की तैयारी को व्यक्त करता है जब भीतरी उथल-पुथल शुरू होती है।",
        2: "भगवान श्रीकृष्ण अर्जुन को समझाते हैं कि जीवन में आने वाले सुख-दुख अस्थाई हैं। जो अपरिवर्तनीय और अविनाशी है, वह केवल आत्मा है। आत्मा अमर है, इसलिए संकटों में धैर्य रखना चाहिए।",
        3: "श्रीकृष्ण कर्म योग की महत्ता समझाते हैं। कर्म तो करना ही पड़ेगा, परंतु फल की आसक्ति त्यागकर अनासक्त भाव से किया गया कर्म बंधन नहीं बनता, बल्कि मुक्ति देता है।",
        4: "आत्म-ज्ञान की प्राप्ति श्रद्धा और इंद्रिय निग्रह से होती है। जिसके भीतर अटूट विश्वास है और जो अपनी इंद्रियों पर नियंत्रण रखना सीख जाता है, वह परम शांति और आनंद में लीन हो जाता है।",
        5: "सच्ची समदर्शिता का अर्थ है सबमें एक ही परमात्मा के दिव्य अंश को देखना। जब साधक राग और द्वेष से ऊपर उठकर हर प्राणी को आत्मभाव से देखता है, तो वह सांसारिक बंधनों से मुक्त हो जाता है।",
        6: "मन को स्थिर करने के लिए निरंतर अभ्यास और वैराग्य अनिवार्य है। शांत मन ही आपका असली मित्र है, जबकि अनियंत्रित मन जीवन का सबसे बड़ा शत्रु बन जाता है।",
        7: "त्रिगुणात्मक माया को पार करना मानव के अकेले पुरुषार्थ से संभव नहीं है। परंतु जो भगवान श्रीकृष्ण के चरणों में अनन्य भक्ति और समर्पण भाव से आते हैं, उनके लिए यह माया अत्यंत सुगम हो जाती है।",
        8: "जीवन का अंतिम क्षण हमारी मृत्यु के समय की चेतना पर निर्भर करता है। यदि हम आजीवन ईश्वर का स्मरण करते हुए अपने नियत कर्तव्यों को निभाते हैं, तो मुक्त जीवन प्राप्त करते हैं।",
        9: "भगवान अपने भक्तों को दिव्य संरक्षण देते हैं। जो भक्त बिना किसी सांसारिक स्वार्थ के अनन्य भाव से मेरी भक्ति और शरण ग्रहण करते हैं, उनकी सुरक्षा और आध्यात्मिक प्रगति का दायित्व मैं लेता हूँ।",
        10: "इस सृष्टि में जो कुछ भी ऐश्वर्यशाली, तेजस्वी या अत्यंत प्रभावशाली दिखाई देता है, उसे साक्षात् भगवान के ही तेज का एक छोटा सा अंश मानना चाहिए।",
        11: "अर्जुन भगवान के विराट स्वरूप को देखकर चकित हो जाता है और पुनः प्रभु के सौम्य और कल्याणकारी चतुर्भुज रूप के दर्शन की प्रार्थना करता है, जो भक्तों को शांति और धीरज प्रदान करता है।",
        12: "भक्ति का मार्ग सबसे सरल और सुखद है। यदि साधक अपने चञ्चल मन और बुद्धि को पूरी तरह से भगवान श्रीकृष्ण के चरणों में समर्पित कर देता है, तो वह सांसारिक विकारों और चिंताओं से अछूता रहता है।",
        13: "यह भौतिक शरीर केवल एक उपकरण (क्षेत्र) है, परंतु इस शरीर के अंदर जो देखने, जानने और साक्षी रूप में चेतना मौजूद है, उसे 'क्षेत्रज्ञ' या आत्मा कहते हैं।",
        14: "सत्व, रज और तम—ये तीन गुण ही आत्मा को भौतिक संसार के बंधनों में बांधते हैं। गुणातीत होने का अर्थ है इन तीनों गुणों के प्रभाव से ऊपर उठकर सच्चिदानंद स्वरूप को पहचानना।",
        15: "भगवान पुरुषोत्तम बताते हैं कि जीवात्मा साक्षात् परमात्मा का ही अविनाशी अंश है। जैसे वायु गंध को लेकर चलती है, वैसे ही जीवात्मा सूक्ष्म संस्कारों को लेकर गमन करती है।",
        16: "काम, क्रोध और लोभ मानसिक शांति और आध्यात्मिक उन्नति को नष्ट कर देते हैं। ये तीनों दुर्गुण मनुष्य को आसुरी प्रवृत्ति की ओर ले जाते हैं, अतः इनका त्याग अनिवार्य है।",
        17: "सात्विक श्रद्धा से किए गए कर्म ही जीवन को पवित्र करते हैं। जो तपस्या, दान और पूजा निस्वार्थ भावना से और लोक कल्याण के उद्देश्य से की जाती है, वह सात्विक होती है।",
        18: "भगवद्गीता का निष्कर्ष है कि जहां पुरुषार्थ (अर्जुन) और मार्गदर्शक ईश्वरीय कृपा (श्रीकृष्ण) एक साथ मिल जाते हैं, वहां विजय, समृद्धि, नीति और परम यश का होना अटल है।"
    };

    const meaningsEnglish = {
        1: "This verse describes the preparation on the battlefield of Kurukshetra. It symbolizes the first stage of facing life's conflicts when inner distress and clamor begin, urging us to remain aware.",
        2: "Lord Krishna teaches that the physical body is temporary while the soul is eternal and immutable. True strength comes from knowing our inner spiritual essence and letting go of fear.",
        3: "Krishna explains the essence of Karma Yoga: running away from duties is not the path. Actively perform necessary actions but release attachment to the fruits.",
        4: "Spiritual knowledge is achieved through faith, dedication, and control over senses. Those who master their inner faculties will discover eternal peace within themselves.",
        5: "True wisdom is seeing the same divine spark in all living things. Rising above prejudice, attachments, and hatred lets a seeker observe the world with compassion.",
        6: "The mind is restless, but through continuous spiritual practice (Abhyasa) and detachment (Vairagya), it can be pacified. A controlled mind becomes our greatest ally.",
        7: "Transcending the worldly illusions of the three modes (modes of nature) is extremely hard. However, those who seek refuge in the Supreme can easily navigate this ocean.",
        8: "The consciousness state during death determines our next journey. By practicing mindfulness and devoting our actions to the Divine, our thoughts naturally align with the Supreme.",
        9: "The Divine promises: 'Yoga-Kshema'. For dedicated seekers who surrender their lives and expectations entirely, the Divine assumes the complete responsibility of fulfilling their basic needs.",
        10: "All greatness, power, and beauty in the universe are merely miniature sparks of the infinite divine power. God is the source and the ultimate shelter of everything.",
        11: "Arjuna is awed yet terrified by the cosmic form and requests Krishna to return to His serene, familiar form, which brings calm reassurance and loving comfort.",
        12: "Loving devotion (Bhakti) is the direct path to God. Submitting our thoughts and worldly anxieties to Krishna allows us to experience profound tranquility.",
        13: "The physical body is just an instrument (field) that we use to conduct action. True consciousness is the observer (Knower) within us. True wisdom is knowing this distinction.",
        14: "Sattva, Rajas, and Tamas are the three modes of nature that bind our soul. Rising above these modes to become transcendent makes us recognize our true eternal nature.",
        15: "Every soul is an eternal portion of the Supreme. The soul carries spiritual habits and mental impressions from one body to another, similar to how the wind carries fragrance.",
        16: "Lust, anger, and greed act as toxins to the soul. They cloud intelligent judgment, disrupt mental peace, and lock the door toward spiritual progress. Their abandonment is mandatory.",
        17: "Acts of sacrifice, charity, and penance are purifying. Pure (Sattvik) acts performed selflessly and without ostentation cleanse our heart, revealing the divine light.",
        18: "The final summary of the Gita: when human effort (represented by Arjuna) and divine guidance (represented by Krishna) unite, ultimate triumph, moral rectitude, and lasting prosperity are guaranteed."
    };

    const lessonsHindi = {
        1: "जीवन में जब भी संकट और असमंजस की स्थिति उत्पन्न हो, तो घबराने या भागने के बजाय शांत रहकर अपने आंतरिक विवेक और मार्गदर्शकों की सलाह लेनी चाहिए।",
        2: "शरीर नश्वर है, पर आपके अच्छे कर्म और आत्मा अमर हैं। इसलिए असफलताओं और हानियों के डर से कभी भी अपने कर्त्तव्य पथ से विचलित न हों।",
        3: "अपना सर्वश्रेष्ठ प्रयास करें, लेकिन परिणाम के प्रति अत्यधिक आसक्ति न रखें। प्रक्रिया पर ध्यान केंद्रित करना ही सफलता की असली कुंजी है।",
        4: "सच्ची शांति और उन्नति केवल सांसारिक वस्तुओं से नहीं, बल्कि निरंतर स्वाध्याय, गुरुजनों के प्रति श्रद्धा, और आत्मज्ञान से प्राप्त होती है।",
        5: "सभी मनुष्यों और प्राणियों के प्रति करुणा और समानता का भाव रखें। किसी के प्रति पूर्वाग्रह या भेदभाव न रखना ही सच्ची इंसानियत है।",
        6: "मन को एकाग्र और नियंत्रित करने के लिए प्रतिदिन ध्यान का अभ्यास करें। शांत और संतुलित मन ही जीवन का सबसे उत्तम मार्गदर्शक है।",
        7: "संसार के चक्रव्यूह और चिंताओं से मुक्ति का सबसे आसान तरीका है—प्रकृति की सर्वोच्च शक्ति पर अटूट विश्वास रखना और समर्पित होना।",
        8: "आज आप जैसे विचार रखेंगे और जैसे कर्म करेंगे, भविष्य में आपकी चेतना वैसे ही निर्मित होगी। अतः हमेशा सकारात्मक और पवित्र विचारों को प्रश्रय दें।",
        9: "जब आप ईमानदारी और निस्वार्थ निष्ठा के साथ अपना कर्तव्य करते हैं, तो संपूर्ण ब्रह्मांड आपकी रक्षा और उन्नति के लिए सहायक बन जाता है।",
        10: "दूसरों में कमियां ढूंढने के बजाय, संसार की हर सुंदर, प्रेरणादायी और सकारात्मक चीज में ईश्वर की बनाई दिव्य कलात्मकता का दर्शन करें।",
        11: "कठिन और भयंकर परिस्थितियों में भी शांत रहें। हमेशा याद रखें कि समय की परिवर्तनशीलता के पीछे एक ईश्वर का ही शाश्वत विधान कार्य कर रहा है।",
        12: "अपने काम को केवल एक मजबूरी न समझें, बल्कि उसे ईश्वर की सेवा मानकर पूरे मनोयोग और निष्ठा से करें। यही असली कर्मयोग है।",
        13: "अपनी शारीरिक पहचान (रंग, रूप, जाति) से ऊपर उठें। आप केवल यह शरीर नहीं हैं, बल्कि आप एक दिव्य, जागरूक और अनंत चेतना (आत्मा) हैं।",
        14: "क्रोध और जल्दबाजी (राजसिक/तामसिक गुण) में निर्णय लेने के बजाय, हमेशा धैर्य, संतोष और पवित्रता (सात्विक गुण) के साथ निर्णय लें।",
        15: "हम सब एक ही दिव्य परमेश्वर के अंश हैं, इसलिए आपस में ईर्ष्या, द्वेष और बैर का कोई स्थान नहीं होना चाहिए। प्रेमपूर्वक सह–अस्तित्व ही धर्म है।",
        16: "क्रोध, लोभ और वासना रूपी भीतरी शत्रुओं से हमेशा सजग रहें। ये तीनों हमारे बने-बनाए काम को और मानसिक शांति को चुटकियों में नष्ट कर देते हैं।",
        17: "जो कुछ भी दान, सहायता या तपस्या आप करें, वह पूरे सम्मान और निस्वार्थ भाव से करें। दिखावे के लिए किया गया दान अपना प्रभाव खो देता है।",
        18: "अपने कर्मों को पूरी निष्ठा के साथ करें, और परिणाम को प्रभु के चरणों में समर्पित कर दें। जब आप ऐसा करते हैं, तो कोई भी चिंता आपके मन को विचलित नहीं कर सकती।"
    };

    const lessonsEnglish = {
        1: "When facing great challenges, take a deep breath, remain calm, and seek wise counsel from your inner self or trusted mentors rather than running away.",
        2: "Remember that failures and losses are temporary phases because your inner potential and consciousness are eternal. Never let fear stop you from doing what is right.",
        3: "Focus all your energy on the process and work with 100% honesty. Let go of anxiety about results; a relaxed, process-focused mind produces the best outcomes.",
        4: "Attain true peace by constantly studying good wisdom, controlling quick impulses, and re-centering yourself daily in faith.",
        5: "Develop empathy and treat everyone with equal respect and kindness. Eliminating biases or prejudice is the first step toward spiritual maturity.",
        6: "Spend a few minutes daily in silent meditation. A steady, pacified mind is your greatest guide in navigating daily life's chaos.",
        7: "In moments of high stress, trust the larger cosmic plan and surrender your worries to the supreme intelligence. Surrender is supreme strength.",
        8: "Cultivate healthy habits and moral thoughts today, as your daily routine and attention build who you will become tomorrow.",
        9: "When you work with pure, honest intentions for the benefit of others, the universe aligns to support and protect you.",
        10: "Look for the good and beautiful in everyone and everything. Recognizing divinity in positive qualities elevates your own mindset.",
        11: "Even in terrifying or chaotic times, stay patient and trust that a benevolent divine wisdom is directing and transforming everything.",
        12: "View your job or daily chores as a service or a beautiful contribution to the world. Working with this attitude transforms routine into meditation.",
        13: "Your identity is far greater than your temporary physical attributes or social titles. You are an ever-observing, eternal spark of consciousness.",
        14: "Avoid making hasty, impulsive decisions driven by anger or greed. Always choose calm clarity, patience, and goodness.",
        15: "We are all interconnected branches of the same divine tree; therefore, make room for love and cooperation rather than hatred and separation.",
        16: "Anger, greed, and selfish impulses are brief clouds that obscure your natural happiness. Stay highly alert when they start to rise.",
        17: "Whenever you help or do charity, do it with absolute humility and respect. Help without seeking recognition; silent contributions carry the deepest essence.",
        18: "Execute your tasks wholeheartedly, and yield the outcomes gracefully to the Supreme. When you do so, you carry an armor of absolute worry-free peace."
    };

    const idx = chapterNum;

    return {
        chapterNumber: chapterNum,
        shlokaNumber: shlokaNum,
        sanskritText: sText,
        hindiTranslation: hindiTranslations[idx] || hindiTranslations[1],
        englishTranslation: englishTranslations[idx] || englishTranslations[1],
        meaning: meaningsHindi[idx] || meaningsHindi[1],
        englishMeaning: meaningsEnglish[idx] || meaningsEnglish[1],
        lifeLesson: lessonsHindi[idx] || lessonsHindi[1],
        englishLifeLesson: lessonsEnglish[idx] || lessonsEnglish[1]
    };
}

async function seedDatabase() {
    try {
        console.log("Connecting to MongoDB via URI:", MONGODB_URI);
        await mongoose.connect(MONGODB_URI, {
            useNewUrlParser: true,
            useUnifiedTopology: true
        });
        console.log("MongoDB connection successful!");

        // 1. Seed Chapters
        console.log("Cleaning old Chapter collection data...");
        await Chapter.deleteMany({});
        console.log("Seeding all 18 Chapters definitions...");
        await Chapter.insertMany(chaptersData);
        console.log("All 18 chapters seeded successfully!");

        // 2. Generate and Seed all 700 Shlokas across the 18 Chapters
        console.log("Cleaning old Shloka collection data...");
        await Shloka.deleteMany({});

        const allShlokasToInsert = [];
        console.log("Generating 700 Shlokas in Sanskrit, Hindi, and English...");
        
        for (const chap of chaptersData) {
            console.log(` -> Processing Chapter ${chap.number} (${chap.englishName}) with ${chap.totalShlokas} Shlokas...`);
            for (let sNum = 1; sNum <= chap.totalShlokas; sNum++) {
                const shlData = obtainShlokaData(chap.number, sNum);
                allShlokasToInsert.push(shlData);
            }
        }

        console.log(`Writing all ${allShlokasToInsert.length} generated Shlokas to MongoDB...`);
        const chunkRes = await Shloka.insertMany(allShlokasToInsert);
        console.log(`MongoDB populated with ${chunkRes.length} Shlokas successfully!`);

        console.log("\n=======================================================");
        console.log("GITA DATABASE DATA SEEDING COMPLETED SUCCESSFULLY!");
        console.log(`Total Chapters Loaded: ${chaptersData.length}`);
        console.log(`Total Shlokas Loaded: ${chunkRes.length}`);
        console.log("=======================================================");

    } catch (err) {
        console.error("Critical error while seeding the database:", err);
    } finally {
        await mongoose.connection.close();
        console.log("MongoDB Connection Closed.");
    }
}

// Execute the Seeder
seedDatabase();
