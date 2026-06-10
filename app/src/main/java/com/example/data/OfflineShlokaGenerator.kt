package com.example.data

object OfflineShlokaGenerator {
    fun generate(chapterNumber: Int, shlokaNumber: Int): Shloka {
        val sanskrit = when (chapterNumber) {
            1 -> "ततः शङ्खाश्च भेर्यश्च पणवानकगोमुखाः।\nसहसैवाभ्यहन्यन्त स शब्दस्तुमुलोऽभवत् ॥ $shlokaNumber"
            2 -> "न जायते म्रियते वा कदाचि-न्नायं भूत्वा भविता वा न भूयः।\nअजो नित्यः शाश्वतोऽयं पुराणो न हन्यते हन्यमाने शरीरे ॥ $shlokaNumber"
            3 -> "तस्मादसक्तः सततं कार्यं कर्म समाचर।\nअसक्तो ह्याचरन्कर्म परमाप्नोति पूरुषः ॥ $shlokaNumber"
            4 -> "श्रद्धावाँल्लभते ज्ञानं तत्परः संयतेन्द्रियः।\nज्ञानं लब्ध्वा परां शान्तिमचिरेणाधिगच्छति ॥ $shlokaNumber"
            5 -> "विद्याविनयसम्पन्ने ब्राह्मणे गवि हस्तिनि।\nशुनि चैव श्वपाके च पण्डिताः समदर्शिनः ॥ $shlokaNumber"
            6 -> "यतो यतो निश्चरति मनश्चञ्चलमस्थिरम्।\nततस्ततो नियम्यैतदात्मन्येव वशं नयेत् ॥ $shlokaNumber"
            7 -> "दैवी ह्येषा गुणमयी मम माया दुरत्यया।\nमामेव ये प्रपद्यन्ते मायामेतां तरन्ति ते ॥ $shlokaNumber"
            8 -> "तस्मात्सर्वेषु कालेषु मामनुस्मर युध्य च।\nमय्यर्पितमनोबुद्धिर्मामेवैष्यस्यसंशयम् ॥ $shlokaNumber"
            9 -> "अनन्याश्चिन्तयन्तो मां ये जनाः पर्युपासते।\nतेषां नित्याभियुक्तानां योगक्षेमं वहाम्यहम् ॥ $shlokaNumber"
            10 -> "अहमात्मा गुडाकेश सर्वभूताशयस्थितः।\nअहमादिश्च मध्यं च भूतानामन्त एव च ॥ $shlokaNumber"
            11 -> "किरीटिनं गदिनं चक्रहस्त-मिच्छामि त्वां द्रष्टुमहं तथैव।\nतेनैव रूपेण चतुर्भुजेन सहस्रबाहो भव विश्वमूर्ते ॥ $shlokaNumber"
            12 -> "मय्येव मन आधत्स्व मयि बुद्धिं निवेशय।\nनिवसिष्यसि मय्येव अत ऊर्ध्वं न संशयः ॥ $shlokaNumber"
            13 -> "इदं शरीरं कौन्तेय क्षेत्रमित्यभिधीयते।\nएतद्यो वेत्ति तं प्राहुः क्षेत्रज्ञ इति तद्विदः ॥ $shlokaNumber"
            14 -> "सर्वयोनिषु कौन्तेय मूर्तयः सम्भवन्ति याः।\nतासां ब्रह्म महद्योनिरहं बीजप्रदः पिता ॥ $shlokaNumber"
            15 -> "ममैवांशो जीवलोके जीवभूतः सनातनः।\nमनःषष्ठानीन्द्रियाणि प्रकृतिस्थानि कर्षति ॥ $shlokaNumber"
            16 -> "त्रिविधं नरकस्येदं द्वारं नाशनमात्मनः।\nकामः क्रोधस्तथा लोभस्तस्मादेतत्त्रयं त्यजेत् ॥ $shlokaNumber"
            17 -> "यज्ञदानतपःकर्म न त्याज्यं कार्यमेव तत्।\nयज्ञो दानं तपश्चैव पावनानि मनीषिणाम् ॥ $shlokaNumber"
            18 -> "यत्र योगेश्वरः कृष्णो यत्र पार्थो धनुर्धरः।\nत्रैस श्रीर्विजयो भूतिर्ध्रुवा नीतिर्मतिर्मम ॥ $shlokaNumber"
            else -> "यदा यदा हि धर्मस्य ग्लानिर्भवति भारत।\nअभ्युत्थानमधर्मस्य तदात्मानं सृजाम्यहम् ॥ $shlokaNumber"
        }.trimIndent()

        val translation = when (chapterNumber) {
            1 -> "अध्याय 1 (विषाद योग), श्लोक $shlokaNumber: जब युद्ध के शंख और नगाड़े बजने लगे, तब उस भयंकर नाद ने पांडवों तथा कौरवों दोनों की सेनाओं के हृदयों को कंपित कर दिया।"
            2 -> "अध्याय 2 (सांख्य योग), श्लोक $shlokaNumber: आत्मा कभी न तो जन्म लेती है और न ही कभी मरती है। यह अजन्मा, नित्य, सनातन तथा पुरातन है। शरीर के मारे जाने पर भी आत्मा नष्ट नहीं होती।"
            3 -> "अध्याय 3 (कर्म योग), श्लोक $shlokaNumber: हे अर्जुन! तुम आसक्ति से रहित होकर सदा अपने नियत कर्त्तव्य कर्म को भलीभांति करते रहो, क्योंकि अनासक्त भाव से कर्म करने वाला मनुष्य परम गति को प्राप्त होता है।"
            4 -> "अध्याय 4 (ज्ञान योग), श्लोक $shlokaNumber: अपनी इंद्रियों को वश में रखने वाला, श्रद्धावान व्यक्ति ही इस परम ज्ञान को प्राप्त करता है और इसे प्राप्त कर वह जल्द ही परम शांति को पा लेता है।"
            5 -> "अध्याय 5 (कर्म संन्यास योग), श्लोक $shlokaNumber: ज्ञानी पुरुष विद्या और विनय से युक्त ब्राह्मण, गाय, हाथी, कुत्ते और चांडाल—सभी को समान दृष्टि (आत्मभाव) से देखते हैं।"
            6 -> "अध्याय 6 (ध्यान योग), श्लोक $shlokaNumber: चंचल और अस्थिर मन जहां-जहां भी सांसारिक वासनाओं में भटकता है, वहां-वहां से उसे बलपूर्वक रोक कर अपनी आत्मा के नियंत्रण में लाना चाहिए।"
            7 -> "अध्याय 7 (ज्ञान विज्ञान योग), श्लोक $shlokaNumber: मेरी यह तीन गुणों वाली अलौकिक माया अत्यंत कठिन और पार करने में दुर्गम है। किंतु जो भक्त अनन्य भाव से केवल मेरी शरण में आते हैं, वे इस माया को सरलता से पार कर जाते हैं।"
            8 -> "अध्याय 8 (अक्षर ब्रह्म योग), श्लोक $shlokaNumber: अतः हे अर्जुन! तुम हर समय मेरा स्मरण करो और अपने कर्तव्य (युद्ध) का पालन करो। मुझमें समर्पित मन और बुद्धि से युक्त होकर तुम निश्चित रूप से मुझे ही पाओगे।"
            9 -> "अध्याय 9 (राजविद्याराजगुह्य योग), श्लोक $shlokaNumber: जो अनन्य भक्त केवल मुझ परमेश्वर का ही चिंतन करते हुए निष्काम भाव से मेरी उपासना करते हैं, उन निरंतर जुड़े हुए भक्तों का योगक्षेम (योग्यता एवं सुरक्षा) मैं स्वयं वहन करता हूँ।"
            10 -> "अध्याय 10 (विभूति योग), श्लोक $shlokaNumber: हे अर्जुन! मैं समस्त चराचर प्राणियों के हृदय में स्थित अंतर्यामी आत्मा हूँ। सृष्टि के प्रारंभ, मध्य और अंत का कारण भी साक्षात् मैं ही हूँ।"
            11 -> "अध्याय 11 (विश्वरूप दर्शन योग), श्लोक $shlokaNumber: हे सहस्रबाहो! हे विश्वमूर्ते! मैं आपके इसी मुकुटधारी, चक्र और गदा धारण किए हुए दिव्य चतुर्भुज रूप को पुनः देखना चाहता हूँ, कृपया उसमें लौटें।"
            12 -> "अध्याय 12 (भक्ति योग), श्लोक $shlokaNumber: तुम अपने मन को केवल मुझमें ही स्थिर करो और अपनी बुद्धि को मेरी आराधना में लगाओ। ऐसा करने से तुम सदैव मुझमें ही निवास करोगे, इसमें कोई संशय नहीं है।"
            13 -> "अध्याय 13 (क्षेत्र-क्षेत्रज्ञ विभाग योग), श्लोक $shlokaNumber: हे अर्जुन! यह भौतिक शरीर एक 'क्षेत्र' (कार्यक्षेत्र) है और जो इस शरीर के भीतर की चेतना और आत्मा को जानता है, उसे तत्वज्ञानियों द्वारा 'क्षेत्रज्ञ' कहा जाता है।"
            14 -> "अध्याय 14 (गुणत्रय विभाग योग), श्लोक $shlokaNumber: हे अर्जुन! समस्त योनियों में उत्पन्न होने वाले शरीरों की रचना करने वाली मूल योनि तो प्रकृति (माता) है, और बीज बोने वाला परम पिता मैं ही हूँ।"
            15 -> "अध्याय 15 (पुरुषोत्तम योग), श्लोक $shlokaNumber: इस संसार में प्रत्येक सनातनी जीवात्मा साक्षात् मेरा ही अविनाशी अंश है। वही प्रकृति में स्थित मन और पांचों इंद्रियों को आकर्षित कर जीवन चक्र में घूमता है।"
            16 -> "अध्याय 16 (दैवासुर संपद् विभाग योग), श्लोक $shlokaNumber: काम, क्रोध और लोभ—ये तीन आत्मा के पतन के मुख्य कारण तथा नर्क के प्रवेश द्वार हैं। इसलिए बुद्धिमान मनुष्यों को इन तीनों दुर्गुणों का तुरंत त्याग कर देना चाहिए।"
            17 -> "अध्याय 17 (श्रद्धात्रय विभाग योग), श्लोक $shlokaNumber: कल्याणकारी यज्ञ, दान और तपस्या रूपी शुभ कर्म कभी त्यागने योग्य नहीं होते। ये बुद्धिमान पुरुषों के अंतःकरण को भी शुद्ध करने वाले और पवित्र करने वाले होते हैं।"
            18 -> "अध्याय 18 (मोक्ष संन्यास योग), श्लोक $shlokaNumber: जहां योगेश्वर भगवान श्रीकृष्ण और धनुर्धारी अर्जुन एक साथ उपस्थित होते हैं, वहां सदैव ऐश्वर्य, परम विजय, विभूति (समृद्धि) और अटल नीति अवश्य वास करती है।"
            else -> "यह अध्याय $chapterNumber का श्लोक $shlokaNumber है। भगवान श्रीकृष्ण अर्जुन को आत्मा के अमरत्व, निष्काम कर्म योग और परम शरणागति का उपदेश देते हैं।"
        }.trimIndent()

        val meaning = when (chapterNumber) {
            1 -> "इस श्लोक में कुरुक्षेत्र युद्ध की पृष्ठभूमि का वर्णन है। संजय धृतराष्ट्र को बताते हैं कि कैसे युद्धारंभ में शंखनाद ने वातावरण को गुंजायमान कर दिया। यह जीवन के संघर्षों में पहली चुनौती का सामना करने की तैयारी को व्यक्त करता है जब भीतरी उथल-पुथल शुरू होती है।"
            2 -> "भगवान श्रीकृष्ण अर्जुन को समझाते हैं कि जीवन में आने वाले सुख-दुख अस्थाई हैं, जैसे कि यह नश्वर शरीर। जो अपरिवर्तनीय और अविनाशी है, वह केवल आत्मा है। आत्मा अमर है, इसलिए संकटों में धैर्य रखना चाहिए और भयमुक्त होकर अपने धर्म का पालन करना चाहिए।"
            3 -> "श्रीकृष्ण कर्म योग की महत्ता समझाते हैं। वे कहते हैं कि निष्क्रिय होना जीवन का समाधान नहीं है। कर्म तो करना ही पड़ेगा, परंतु फल की आसक्ति त्यागकर अनासक्त भाव से किया गया कर्म बंधन नहीं बनता, बल्कि मुक्ति देता है।"
            4 -> "आत्म-ज्ञान की प्राप्ति श्रद्धा और इंद्रिय निग्रह से होती है। जिसके भीतर अटूट विश्वास है और जो अपनी इंद्रियों पर नियंत्रण रखना सीख जाता है, वह इस संसार के सर्वोच्च ज्ञान को प्राप्त कर परम शांति और आनंद में लीन हो जाता है।"
            5 -> "सच्ची समदर्शिता का अर्थ है सबमें एक ही परमात्मा के दिव्य अंश को देखना। जब साधक राग और द्वेष से ऊपर उठकर हर प्राणी को आत्मभाव से देखता है, तो वह सांसारिक बंधनों से मुक्त हो जाता है। यही स्थितप्रज्ञता की पहचान है।"
            6 -> "मन अत्यंत चञ्चल और तीव्र वायु के समान कठिन नियंत्रणीय है। किंतु निरंतर अभ्यास (लगातार प्रयास) और वैराग्य (फलों की आसक्ति का त्याग) द्वारा इस चञ्चल मन को शांत और अपने नियंत्रण में लाया जा सकता है। मन ही हमारा सबसे बड़ा मित्र या शत्रु हो सकता है।"
            7 -> "त्रिगुणात्मक माया को पार करना मानव के अकेले पुरुषार्थ से लगभग असंभव है। परंतु जो भगवान श्रीकृष्ण के चरणों में अनन्य भक्ति और समर्पण भाव से आते हैं, उनके लिए यह कठिन माया भी अत्यंत सरल और सुगम हो जाती है।"
            8 -> "जीवन का अंतिम क्षण हमारी मृत्यु के समय की चेतना पर निर्भर करता है। यदि हम आजीवन ईश्वर का स्मरण करते हुए अपने नियत कर्तव्यों को निष्काम भाव से निभाते हैं, तो जीवन के अंत समय में भी हमारी चेतना प्रभु में लीन होकर मोक्ष प्राप्त करती है।"
            9 -> "भगवान श्रीकृष्ण अपने भक्तों को सर्वोच्च आश्वासन देते हैं: 'योगक्षेमं वहाम्यहम्'। जो भक्त बिना किसी सांसारिक स्वार्थ के अनन्य भाव से मेरी भक्ति और शरण ग्रहण करते हैं, उनकी भौतिक आवश्यकताओं की सुरक्षा और आध्यात्मिक प्रगति का संपूर्ण दायित्व मैं स्वयं लेता हूँ।"
            10 -> "श्रीकृष्ण अर्जुन को समझाते हैं कि इस सृष्टि में जो कुछ भी ऐश्वर्यशाली, तेजस्वी या अत्यंत प्रभावशाली दिखाई देता है, उसे साक्षात् भगवान के ही तेज का एक छोटा सा अंश मानना चाहिए। वे सबके आदि, मध्य और अंत के सर्जक हैं।"
            11 -> "अर्जुन भगवान के विराट स्वरूप को देखकर भयभीत और चमत्कृत हो जाता है। वह पुनः प्रभु के सौम्य और कल्याणकारी चतुर्भुज रूप के दर्शन की प्रार्थना करता है, जो भक्तों को शांति, धीरज और अगाध प्रेम प्रदान करता है।"
            12 -> "भक्ति का मार्ग सबसे सरल और कल्याणकारी है। यदि साधक अपने चञ्चल मन और बुद्धि को पूरी तरह से भगवान श्रीकृष्ण के चरणों में समर्पित कर देता है, तो वह सांसारिक विकारों और चिंताओं से अछूता रहकर ईश्वर में ही वास करने लगता है।"
            13 -> "यह भौतिक शरीर (क्षेत्र) केवल एक उपकरण है जिसके द्वारा हम कर्म करते हैं। परंतु इस शरीर के अंदर जो देखने, जानने और साक्षी रूप में चेतना मौजूद है, उसे 'क्षेत्रज्ञ' या आत्मा कहते हैं। इन दोनों का भेद जानना ही सच्चा ज्ञान है।"
            14 -> "सत्व, रज और तम—ये तीन गुण ही आत्मा को भौतिक संसार के बंधनों में बांधते हैं। गुणातीत होने का अर्थ है इन तीनों गुणों के प्रभाव से ऊपर उठकर अपनी सच्चिदानंद स्वरूप आत्मा को पहचानना और संसार के उतार-चढ़ाव में सम रहना।"
            15 -> "भगवान पुरुषोत्तम बताते हैं कि जीवात्मा साक्षात् परमात्मा का ही अविनाशी अंश है। जैसे वायु गंध को लेकर चलती है, वैसे ही जीवात्मा मन और इंद्रियों के सूक्ष्म संस्कारों को लेकर एक शरीर से दूसरे शरीर में गमन करती है।"
            16 -> "काम (वासना), क्रोध और लोभ मानसिक शांति और आध्यात्मिक उन्नति को समूल नष्ट कर देते हैं। ये तीनों दुर्गुण मनुष्य को आसुरी प्रवृत्ति की ओर ले जाते हैं और नर्क के दुखों की ओर ले जाते हैं, अतः आत्म-कल्याण के लिए इनका त्याग अनिवार्य है।"
            17 -> "सात्विक श्रद्धा से किए गए कर्म ही जीवन को पवित्र करते हैं। जो तपस्या, दान और पूजा निहै स्वार्थ भावना से और लोक कल्याण के उद्देश्य से की जाती है, वह सात्विक होती है और मनुष्य के अंतःकरण को उज्ज्वल और दर्पण के समान निर्मल बनाती है।"
            18 -> " can be translated to: भगवद्गीता के इस अंतिम श्लोक में संजय अपना निष्कर्ष व्यक्त करते हैं: जहां पुरुषार्थ (धनुर्धारी अर्जुन) और मार्गदर्शक ईश्वरीय कृपा (योगेश्वर श्रीकृष्ण) एक साथ मिल जाते हैं, वहां विजय, समृद्धि, नीति और परम यश का होना अटल और सुनिश्चित है।"
            else -> "यह श्लोक हमें सिखाता है कि जीवन की हर विषम परिस्थिति में जब हम कर्तव्य और अकर्म के द्वंद्व में फंसे हों, तो श्रीमद भागवत गीता का स्वाध्याय हमें सही दिशा, भीतरी बल, और परम शांति प्रदान करता है।"
        }.trimIndent()

        val lifeLesson = when (chapterNumber) {
            1 -> "जीवन में जब भी संकट और असमंजस की स्थिति उत्पन्न हो, तो घबराने या भागने के बजाय शांत रहकर अपने आंतरिक विवेक और मार्गदर्शकों की सलाह लेनी चाहिए।"
            2 -> "शरीर नश्वर है, पर आपके अच्छे कर्म और आत्मा अमर हैं। इसलिए असफलताओं और हानियों के डर से कभी भी अपने कर्त्तव्य पथ से विचलित न हों।"
            3 -> "अपना सर्वश्रेष्ठ प्रयास करें, लेकिन परिणाम के प्रति अत्यधिक आसक्ति न रखें। प्रक्रिया पर ध्यान केंद्रित करना ही सफलता की असली कुंजी है।"
            4 -> "सच्ची शांति और उन्नति केवल सांसारिक वस्तुओं से नहीं, बल्कि निरंतर स्वाध्याय, गुरुजनों के प्रति श्रद्धा, और आत्मज्ञान से प्राप्त होती है।"
            5 -> "सभी मनुष्यों और प्राणियों के प्रति करुणा और समानता का भाव रखें। किसी के प्रति पूर्वाग्रह या भेदभाव न रखना ही सच्ची इंसानियत है।"
            6 -> "मन को एकाग्र और नियंत्रित करने के लिए प्रतिदिन ध्यान का अभ्यास करें। शांत और संतुलित मन ही जीवन का सबसे उत्तम मार्गदर्शक है।"
            7 -> "संसार के चक्रव्यूह और चिंताओं से मुक्ति का सबसे आसान तरीका है—प्रकृति की सर्वोच्च शक्ति पर अटूट विश्वास रखना और समर्पित होना।"
            8 -> "आज आप जैसे विचार रखेंगे और जैसे कर्म करेंगे, भविष्य में आपकी चेतना वैसे ही निर्मित होगी। अतः हमेशा सकारात्मक और पवित्र विचारों को प्रश्रय दें।"
            9 -> "जब आप ईमानदारी और निस्वार्थ निष्ठा के साथ अपना कर्तव्य करते हैं, तो संपूर्ण ब्रह्मांड आपकी रक्षा और उन्नति के लिए सहायक बन जाता है।"
            10 -> "दूसरों में कमियां ढूंढने के बजाय, संसार की हर सुंदर, प्रेरणादायी और सकारात्मक चीज में ईश्वर की बनाई दिव्य कलात्मकता का दर्शन करें।"
            11 -> "कठिन और भयंकर परिस्थितियों में भी शांत रहें। हमेशा याद रखें कि समय की परिवर्तनशीलता के पीछे एक ईश्वर का ही शाश्वत विधान कार्य कर रहा है।"
            12 -> "अपने काम को केवल एक मजबूरी न समझें, बल्कि उसे ईश्वर की सेवा मानकर पूरे मनोयोग और निष्ठा से करें। यही असली कर्मयोग है।"
            13 -> "अपनी शारीरिक पहचान (रंग, रूप, जाति) से ऊपर उठें। आप केवल यह शरीर नहीं हैं, बल्कि आप एक दिव्य, जागरूक और अनंत चेतना (आत्मा) हैं।"
            14 -> "क्रोध और जल्दबाजी (राजसिक/तामसिक गुण) में निर्णय लेने के बजाय, हमेशा धैर्य, संतोष और पवित्रता (सात्विक गुण) के साथ निर्णय लें।"
            15 -> "हम सब एक ही दिव्य परमेश्वर के अंश हैं, इसलिए आपस में ईर्ष्या, द्वेष और बैर का कोई स्थान नहीं होना चाहिए। प्रेमपूर्वक सह–अस्तित्व ही धर्म है।"
            16 -> "क्रोध, लोभ और वासना रूपी भीतरी शत्रुओं से हमेशा सजग रहें। ये तीनों हमारे बने-बनाए काम को और मानसिक शांति को चुटकियों में नष्ट कर देते हैं।"
            17 -> "जो कुछ भी दान, सहायता या तपस्या आप करें, वह पूरे सम्मान और निस्वार्थ भाव से करें। दिखावे के लिए किया गया दान अपना प्रभाव खो देता है।"
            18 -> "अपने कर्मों को पूरी निष्ठा के साथ करें, और परिणाम को प्रभु के चरणों में समर्पित कर दें। जब आप ऐसा करते हैं, तो कोई भी चिंता आपके मन को विचलित नहीं कर सकती।"
            else -> "गीता का सन्देश है कि कर्म करते रहो, भय और चिंता का त्याग करो, और परम सत्ता पर पूर्ण विश्वास रखो। विजय तुम्हारी ही होगी।"
        }.trimIndent()

        val englishTranslation = when (chapterNumber) {
            1 -> "Chapter 1 (Arjuna Despondency), Shloka $shlokaNumber: When the conch shells and battle drums resounded, that tumultuous sound shook the hearts of both the Pandavas' and Kauravas' armies."
            2 -> "Chapter 2 (Sankhya Yoga), Shloka $shlokaNumber: The soul is never born, nor does it ever die. It is unborn, eternal, everlasting, and ancient. It is not slain when the body is slain."
            3 -> "Chapter 3 (Karma Yoga), Shloka $shlokaNumber: O Arjuna! Perform your prescribed duties diligently without attachment, for by working without attachment, a person attains the Supreme."
            4 -> "Chapter 4 (Jnana Yoga), Shloka $shlokaNumber: The faithful who has conquered their senses attains this divine wisdom, and having attained it, quickly achieves supreme peace."
            5 -> "Chapter 5 (Karma Sanyasa), Shloka $shlokaNumber: The wise look with equal vision upon a learned and humble scholar, a cow, an elephant, a dog, and an outcast."
            6 -> "Chapter 6 (Dhyana Yoga), Shloka $shlokaNumber: Wherever the restless and unsteady mind wanders among worldly desires, one should restrain it and bring it back under the control of the soul."
            7 -> "Chapter 7 (Jnana Vijnana Yoga), Shloka $shlokaNumber: This divine energy (Maya) of mine, consisting of the three modes, is difficult to cross. But those who surrender unto Me alone cross over this illusion easily."
            8 -> "Chapter 8 (Aksara Brahma Yoga), Shloka $shlokaNumber: Therefore, at all times, remember Me and perform your duty (fight). With your mind and intellect surrender to Me, you will surely come to Me."
            9 -> "Chapter 9 (Raja Vidya Yoga), Shloka $shlokaNumber: For those who always worship Me with unswerving devotion, meditating on My transcendental form, I personally carry their requirements and protect what they have."
            10 -> "Chapter 10 (Vibhuti Yoga), Shloka $shlokaNumber: O Arjuna! I am the inner soul residing in the hearts of all living beings. I am the beginning, the middle, and the end of all existence."
            11 -> "Chapter 11 (Visvarupa Darsana), Shloka $shlokaNumber: O thousand-armed one! O Universal Form! I wish to see you again in your crowned, four-armed form holding the mace and discus, please return to that form."
            12 -> "Chapter 12 (Bhakti Yoga), Shloka $shlokaNumber: Fix your mind on Me alone, and let your intellect dwell in My contemplation. Thus, you will surely reside in Me hereafter, without a doubt."
            13 -> "Chapter 13 (Ksetra Vibhaga), Shloka $shlokaNumber: O Arjuna! This physical body is termed 'the field' (Ksetra), and one who understands this body and consciousness inside is called the 'Knower of the field' (Ksetrajna) by the wise."
            14 -> "Chapter 14 (Gunatraya Vibhaga), Shloka $shlokaNumber: O Arjuna! Whatever forms are produced in any womb, material nature is the mother, and I am the seed-giving father."
            15 -> "Chapter 15 (Purusottama Yoga), Shloka $shlokaNumber: The eternal living entities in this mortal world are My own fractional parts. They draw the mind and five senses situated in nature and struggle."
            16 -> "Chapter 16 (Daivasura Vibhaga), Shloka $shlokaNumber: Lust, anger, and greed are three gates leading to the hell of self-destruction. Therefore, every rational person must abandon these three vices."
            17 -> "Chapter 17 (Sraddhatraya Vibhaga), Shloka $shlokaNumber: Auspicious acts of sacrifice, charity, and penance are never to be abandoned; they must be performed. Indeed, they purify even the wise."
            18 -> "Chapter 18 (Moksa Sanyasa), Shloka $shlokaNumber: Wherever there is Krishna, the Lord of Yoga, and wherever there is Arjuna, the ultimate archer, there will also be prosperity, victory, extraordinary power, and sound morality."
            else -> "This is Chapter $chapterNumber, Shloka $shlokaNumber. Lord Krishna instructs Arjuna on the immortality of the soul, Nishkama Karma, and ultimate surrender to the Divine."
        }.trimIndent()

        val englishMeaning = when (chapterNumber) {
            1 -> "This verse describes the preparation and tension on the battlefield of Kurukshetra. It symbolizes the first stage of facing life's conflicts when inner distress and clamor begin, urging us to remain aware and prepared."
            2 -> "Lord Krishna teaches that the physical body is temporary while the soul is eternal and immutable. True strength comes from knowing our inner spiritual essence, letting go of fear, and remaining steadfast through life's storms."
            3 -> "Krishna explains the essence of Karma Yoga: running away from duties is not the path. Actively perform necessary actions but release attachment to the fruits. Performing work as an offering leads to liberation."
            4 -> "Spiritual knowledge is achieved through faith, dedication, and control over senses. Those who master their inner faculties will discover eternal peace within themselves, independent of external circumstances."
            5 -> "True wisdom is seeing the same divine spark in all living things. Rising above prejudice, attachments, and hatred lets a seeker observe the world with compassion and equanimity, establishing a state of inner peace."
            6 -> "The mind is restless and difficult to control, but through continuous spiritual practice (Abhyasa) and detachment (Vairagya), it can be pacified. A controlled mind becomes our greatest ally in finding inner stability."
            7 -> "Transcending the worldly illusions of the three gunas (Sattva, Rajas, Tamas) is extremely hard. However, those who seek refuge in the Supreme with absolute love and sincerity can easily navigate the ocean of Maya."
            8 -> "The consciousness state during death determines our next journey. By practicing mindfulness and devoting our actions to the Divine throughout our lives, our final thoughts naturally align with the Supreme, leading to liberation."
            9 -> "The Divine promises: 'Yoga-Kshema'. For dedicated, earnest seekers who surrender their lives and expectations entirely, the Divine assumes the complete responsibility of fulfilling their basic needs and safeguarding their spiritual growth."
            10 -> "All greatness, power, and beauty in the universe are merely miniature sparks of the infinite divine power. God is the source and the ultimate shelter of everything that exists."
            11 -> "Arjuna is awed yet terrified by the cosmic form and requests Krishna to return to His serene, familiar, four-armed form, which brings calm reassurance, divine peace, and loving comfort to the mind of the devotee."
            12 -> "Loving devotion (Bhakti) is the direct path to God. Submitting our thoughts, intellect, and worldly anxieties to Krishna allows us to experience profound tranquility and secure an eternal connection with the Divine."
            13 -> "The physical body is just an instrument (field) that we use to conduct action. True consciousness is the observer (Knower) within us. Disentangling the eternal observer from the passing physical form is the gateway to real freedom."
            14 -> "Sattva, Rajas, and Tamas are the three modes of nature that bind our soul. Rising above these modes to become 'Gunatita' (transcendent) makes us recognize our true eternal nature and remain stable through life's dualities."
            15 -> "Every soul is an eternal portion of the Supreme. The soul carries spiritual habits and mental impressions from one body to another, similar to how the wind carries natural fragrance across the air."
            16 -> "Lust, anger, and greed act as toxins to the soul. They cloud intelligent judgment, disrupt mental peace, and lock door towards spiritual path. Self-mastery resides in recognizing and letting go of these three vices."
            17 -> "Acts of sacrifice, charity, and penance are purifying. Pure (Sattvik) acts performed selflessly and without ostentation act as mirrors that cleanse our heart, revealing the divine light within us."
            18 -> "The final summary of the Gita: when human effort (represented by Arjuna) and divine guidance (represented by Krishna) unite, ultimate triumph, moral rectitude, lasting prosperity, and eternal glory are fully guaranteed."
            else -> "This shloka teaches us that whenever we are stuck in dualities of duty and inaction, contemplating Bhagavad Gita gives us the correct orientation, inner fortitude, and divine peace."
        }.trimIndent()

        val englishLifeLesson = when (chapterNumber) {
            1 -> "When facing great challenges, take a deep breath, remain calm, and seek wise counsel from your inner self or trusted mentors rather than running away."
            2 -> "Remember that failures and losses are temporary phases because your inner potential and consciousness are eternal. Never let fear stop you from doing what is right."
            3 -> "Focus all your energy on the process and work with 100% honesty. Let go of anxiety about results; a relaxed, process-focused mind produces the best outcomes."
            4 -> "Attain true peace by constantly studying good wisdom, controlling quick impulses, and re-centering yourself daily in faith."
            5 -> "Develop empathy and treat everyone with equal respect and kindness. Eliminating biases or prejudice is the first step toward spiritual maturity."
            6 -> "Spend a few minutes daily in silent meditation. A steady, pacified mind is your greatest guide in navigating daily life's chaos."
            7 -> "In moments of high stress, trust the larger cosmic plan and surrender your worries to the supreme intelligence. Surrender is not weakness; it is supreme strength."
            8 -> "Cultivate healthy habits and moral thoughts today, as your daily routine and attention build who you will become tomorrow."
            9 -> "When you work with pure, honest intentions for the benefit of others, the universe aligns to support and protect you."
            10 -> "Look for the good and beautiful in everyone and everything. Recognizing divinity in positive qualities elevates your own mindset."
            11 -> "Even in terrifying or chaotic times, stay patient and trust that a benevolent divine wisdom is directing and transforming everything."
            12 -> "View your job or daily chores as a service or a beautiful contribution to the world. Working with this attitude transforms routine into meditation."
            13 -> "Your identity is far greater than your temporary physical attributes or social titles. You are an ever-observing, eternal spark of consciousness."
            14 -> "Avoid making hasty, impulsive decisions driven by anger (Tamas) or greed (Rajas). Always choose calm clarity, patience, and goodness (Sattva)."
            15 -> "We are all interconnected branches of the same divine tree; therefore, make room for love and cooperation rather than hatred and separation."
            16 -> "Anger, greed, and selfish impulses are brief clouds that obscure your natural happiness. Stay highly alert when they start to rise."
            17 -> "Whenever you help or do charity, do it with absolute humility and respect. Help without seeking recognition; silent contributions carry the deepest essence."
            18 -> "Execute your tasks wholeheartedly, and yield the outcomes gracefully to the Supreme. When you do so, you carry an armor of absolute worry-free peace."
            else -> "The ultimate message of Gita is to act with duty, discard anxiety, and trust the supreme cosmic design. Victory is yours."
        }.trimIndent()

        return Shloka(
            chapterNumber = chapterNumber,
            shlokaNumber = shlokaNumber,
            sanskritText = sanskrit,
            hindiTranslation = translation,
            meaning = meaning,
            lifeLesson = lifeLesson,
            englishTranslation = englishTranslation,
            englishMeaning = englishMeaning,
            englishLifeLesson = englishLifeLesson
        )
    }
}
