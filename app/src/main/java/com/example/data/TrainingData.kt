package com.example.data

data class TrainingModule(
    val id: Int,
    val titleBn: String,
    val titleEn: String,
    val icon: String, // Icon name or indicator
    val descriptionBn: String,
    val descriptionEn: String,
    val chapters: List<Chapter>,
    val quizQuestions: List<QuizQuestion>
)

data class Chapter(
    val titleBn: String,
    val titleEn: String,
    val contentBn: String,
    val contentEn: String
)

data class QuizQuestion(
    val id: Int,
    val questionBn: String,
    val questionEn: String,
    val optionsBn: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationBn: String,
    val explanationEn: String
)

object TrainingData {
    val modules = listOf(
        TrainingModule(
            id = 1,
            titleBn = "প্রাথমিক ধারণা ও ফায়ার সার্ভিস পরিচিতি",
            titleEn = "Introduction & Fire Service Overview",
            icon = "star",
            descriptionBn = "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্সের লক্ষ্য, মনোগ্রাম, ইতিহাস এবং সাংগঠনিক কাঠামো সম্পর্কে বিস্তারিত জানুন।",
            descriptionEn = "Learn about the mission, vision, monogram, history, and organizational setup of Bangladesh Fire Service.",
            chapters = listOf(
                Chapter(
                    titleBn = "মিশন, ভিশন, মূলমন্ত্র ও ব্যাখ্যা",
                    titleEn = "Mission, Vision, Motto & Explanation",
                    contentBn = """- মিশন: দুর্যোগ দুর্ঘটনায় জীবন ও সম্পদ রক্ষার মাধ্যমে নিরাপদ বাংলাদেশ গড়ে তোলা। 
- ভিশন: অগ্নিকাণ্ডসহ সকল দুর্যোগ মোকাবেলা ও নাগরিক সুরক্ষা নিশ্চিতকরণের মাধ্যমে এশিয়ার অন্যতম শ্রেষ্ঠ প্রতিষ্ঠান হিসেবে সক্ষমতা অর্জন। 
- মূল মন্ত্র ও ব্যাখ্যা প্রদান: ফায়ার সার্ভিস ও সিভিল ডিফেন্স এর মূল মন্ত্র "গতি, সেবা ও ত্যাগ"।
এখানে গতি বলতে দুর্যোগ দুর্ঘটনায় সবার আগে সবার পাশে ছুটে যাওয়াকে বুঝানো হয়েছে। দ্রুত সেবা প্রদানের দৃঢ় প্রতিজ্ঞাবদ্ধ ফায়ার সার্ভিস ও সিভিল ডিফেন্সের প্রতিটি সদস্য। সেবাই এই প্রতিষ্ঠানের প্রকৃত লক্ষ্য। অগ্নি দুর্ঘটনা সহ সকল প্রকার দুর্যোগ দুর্ঘটনায় প্রথম সাড়া প্রদান করে জীবন ও সম্পদের ক্ষয়ক্ষতি কমিয়ে আনতে সেবার মনোভাব নিয়ে সদা প্রস্তুত প্রতিষ্ঠানের কর্মীরা। মানুষের কল্যাণে সেবা প্রদান করতে গিয়ে যে কোন ত্যাগ স্বীকার করতে এমনকি জীবন উৎসর্গ করতে প্রস্তুত এই প্রতিষ্ঠানের প্রতিটি সদস্য।""".trimIndent(),
                    contentEn = "Vision: To achieve capacity as the premier first responding organization in fires and disasters driven by speed, service, and sacrifice.\n\nMission: Minimizing loss of life and property through hazard prevention, firefighting, rescue, and first aid.\n\nMotto Explanation:\n• Speed: Rapid response to any emergency situation.\n• Service: Protecting lives and property with professional composure.\n• Sacrifice: Devoted commitment to saving others, even at the cost of one's own life."
                ),
                Chapter(
                    titleBn = "মনোগ্রাম ও ব্যাখ্যা",
                    titleEn = "Monogram & Explanation",
                    contentBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্সের মনোগ্রামে একটি তিন ডানাবিশিষ্ট নোঙর, জ্বলন্ত মশাল, এবং ঐতিহ্যবাহী অগ্নি নির্বাপক কুঠার সমন্বিত রয়েছে।\n\n১. তিন ডানাবিশিষ্ট নোঙর: জলপথ, আকাশপথ ও স্থলপথের যেকোনো দুর্যোগে ত্রিমাত্রিক সাড়াদানের প্রতীক।\n২. জ্বলন্ত মশাল: সার্বক্ষণিক প্রস্তুতি ও সাহসিকতার বার্তা প্রকাশ করে।\n৩. কুঠার: মাঠপর্যায়ে উদ্ধার অভিযানের প্রধান ও ঐতিহ্যবাহী হাতিয়ার নির্দেশ করে।",
                    contentEn = "The official monogram represents holistic disaster response. It blends a sea anchor, fire torch, and traditional axes.\n\n1. Three-wing Anchor: Departs tri-dimensional responses over waterways, air, and terrain.\n2. Burning Torch: Embodies alert readiness and unwavering courage.\n3. Crossed Axes: Represents traditional and tactical field rescue operations."
                ),
                Chapter(
                    titleBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্সের সংক্ষিপ্ত ইতিহাস",
                    titleEn = "Brief History of FSCD",
                    contentBn = """ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তরের সংক্ষিপ্ত ইতিহাস
বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তরের ইতিহাস দীর্ঘ ঐতিহ্য, সাহসিকতা ও জনসেবার এক গৌরবময় অধ্যায়। এর শিকড় ব্রিটিশ ভারতীয় সময়ে প্রোথিত হলেও বিভিন্ন ঐতিহাসিক পরিবর্তনের মধ্য দিয়ে প্রতিষ্ঠানটি আজকের রূপ লাভ করেছে।

প্রতিষ্ঠার সূচনা
দ্বিতীয় বিশ্বযুদ্ধের সময় ১৯৪২ সালে এয়ার রেইড প্রিকশন্স (ARP) বিভাগের অধীনে যুদ্ধকালীন জরুরি প্রস্তুতির অংশ হিসেবে বিভিন্ন অঞ্চলে ফায়ার স্টেশন স্থাপন করা হয়। এসব ফায়ার স্টেশনকে কেন্দ্র করে ১৯৪৩ সালের ১ জানুয়ারি “বেঙ্গল ফায়ার সার্ভিস” নামে একটি স্বতন্ত্র বিভাগ প্রতিষ্ঠিত হয়।
১৯৪৭ সালে ভারত বিভক্তির পর তৎকালীন পূর্ব পাকিস্তানে ফায়ার সার্ভিসের কার্যক্রম নতুনভাবে সংগঠিত হয়। ১৯৪৮ সালের ১ অক্টোবর ইস্ট পাকিস্তান ফায়ার সার্ভিস ডাইরেক্টরেট প্রতিষ্ঠা লাভ করে। এ সময় ২৬টি ফায়ার স্টেশন এবং ৪টি নৌ স্টেশন নিয়ে বুড়িগঙ্গা নদীর তীরবর্তী ৫ নম্বর সিমসন রোডের একটি ভবনে এর কার্যক্রম শুরু হয়। কলকাতা ফায়ার ব্রিগেডের অবসরপ্রাপ্ত কর্মকর্তা পি. জে. হোসেন নবগঠিত প্রতিষ্ঠানের প্রথম পরিচালক হিসেবে দায়িত্ব পালন করেন।

সিভিল ডিফেন্সের যাত্রা
ফায়ার সার্ভিসের পাশাপাশি সিভিল ডিফেন্স ব্যবস্থারও বিকাশ ঘটে ব্রিটিশ আমলে। ১৯৩৭ সালের আগস্ট মাসে ব্রিটিশ ভারতে এয়ার রেইড প্রিকশন্স (ARP) কমিটি গঠন করা হয়। এর ধারাবাহিকতায় ১৯৪১ সালের ২৫ অক্টোবর স্বরাষ্ট্র মন্ত্রণালয়ের অধীনে সিভিল ডিফেন্স অধিদপ্তর প্রতিষ্ঠিত হয়।
১৯৪৭ সালের দেশভাগের পর ১৯৫০ সাল পর্যন্ত পাকিস্তানে সিভিল ডিফেন্স কার্যক্রম সীমিত ছিল। পরবর্তীতে প্রয়োজনের তাগিদে ১৯৫০ সালে পাকিস্তান সিভিল ডিফেন্স পুনর্গঠিত হয়। ১৯৫১ সালের সিভিল ডিফেন্স অধ্যাদেশ এবং ১৯৫২ সালের সিভিল ডিফেন্স আইন (আইন নং-৩১) প্রণয়নের মাধ্যমে প্রতিষ্ঠানটি আইনগত স্বীকৃতি লাভ করে।

মহান মুক্তিযুদ্ধে ফায়ার সার্ভিসের অবদান
১৯৭১ সালের মহান মুক্তিযুদ্ধে ফায়ার সার্ভিসের অগ্নিসেনারা অসীম সাহস ও দেশপ্রেমের পরিচয় দেন। জাতির পিতা বঙ্গবন্ধু শেখ মুজিবুর রহমানের আহ্বানে সাড়া দিয়ে তারা প্রত্যক্ষ ও পরোক্ষভাবে স্বাধীনতা সংগ্রামে অংশগ্রহণ করেন।
১৯৭১ সালের ২৫ মার্চ কালরাতে ঢাকায় পাকিস্তানি হানাদার বাহিনীর অগ্রযাত্রা প্রতিরোধ করতে পলাশী ব্যারাক ফায়ার স্টেশনের অগ্নিসেনারা স্থানীয় জনগণের সহযোগিতায় বড় বড় অর্জুন গাছ কেটে পলাশী-লালবাগ সড়কে ব্যারিকেড তৈরি করেন। এতে ক্ষিপ্ত হয়ে হানাদার বাহিনী পলাশী ফায়ার স্টেশনে হামলা চালায় এবং নির্মম হত্যাযজ্ঞ সংঘটিত করে। এই ঘটনায় ৬ জন বীর অগ্নিসেনা শহীদ হন। তাদের আত্মত্যাগ বাংলাদেশের স্বাধীনতার ইতিহাসে চিরস্মরণীয় হয়ে আছে।

স্বাধীনতার পর পুনর্গঠন ও বর্তমান রূপ
১৯৭১ সালের ১৬ ডিসেম্বর মহান মুক্তিযুদ্ধে বিজয়ের পর স্বাধীন বাংলাদেশ পুনর্গঠনের কর্মসূচিতে ফায়ার সার্ভিসকে গুরুত্বপূর্ণ প্রতিষ্ঠানের অংশ হিসেবে অন্তর্ভুক্ত করা হয়।
১৯৭২ সালের ২২ মে একটি অধ্যাদেশের মাধ্যমে তৎকালীন পূর্ব পাকিস্তান ফায়ার ব্রিগেড এর নাম পরিবর্তন করে বাংলাদেশ ফায়ার সার্ভিস এবং পূর্ব পাকিস্তান সিভিল ডিফেন্স এর নাম পরিবর্তন করে বাংলাদেশ সিভিল ডিফেন্স করা হয়।
১৯৭৮ সালে রাজধানীর সিদ্দিক বাজারে ৩ একর জমি অধিগ্রহণের মাধ্যমে ফায়ার সার্ভিসের সদর দপ্তর সদরঘাট থেকে কাজী আলাউদ্দিন রোডে স্থানান্তর করা হয়।
পরবর্তীতে প্রশাসনিক দক্ষতা বৃদ্ধি, ব্যয় সংকোচন এবং জনসেবামূলক কার্যক্রমকে আরও শক্তিশালী করার লক্ষ্যে ১৯৮১ সালের ৯ এপ্রিল ফায়ার সার্ভিস বিভাগ, সিভিল ডিফেন্স বিভাগ এবং সড়ক ও জনপথ বিভাগের রেসکیউ বিভাগকে একীভূত করে “ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তর” প্রতিষ্ঠা করা হয়।
নবগঠিত অধিদপ্তরের সদর দপ্তর স্থাপন করা হয় রাজধানীর কাজী আলাউদ্দিন রোড, সিদ্দিক বাজারস্থ সাবেক ফায়ার সার্ভিস সদর দপ্তর ভবনে। ঐতিহাসিক এই দিন ৯ এপ্রিল বর্তমানে ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তরের প্রতিষ্ঠা দিবস হিসেবে পালিত হয়ে আসছে।

উপসংহার
ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তর আজ শুধু অগ্নিনির্বাপণকারী প্রতিষ্ঠান নয়; এটি দুর্যোগ মোকাবিলা, উদ্ধার অভিযান, জনসচেতনতা বৃদ্ধি এবং মানবসেবায় নিবেদিত একটি আধুনিক ও দক্ষ সেবামূলক সংস্থা। শত প্রতিকূলতার মধ্যেও অগ্নিসেনাদের সাহস, ত্যাগ ও মানবিক দায়বদ্ধতা দেশের মানুষের নিরাপত্তার অন্যতম প্রতীক হয়ে আছে।""".trimIndent(),
                    contentEn = "In 1947, the East Pakistan Fire Service was formed. Later in 1982, the Fire Service Department and Civil Defense Directorate consolidated to form 'Fire Service & Civil Defense' under the Ministry of Home Affairs. This marks a proud history of safety evolution."
                ),
                Chapter(
                    titleBn = "সমৃদ্ধির পথিকৃৎ ও মহাপরিচালকগণ",
                    titleEn = "Pioneers of Development & Director Generals",
                    contentBn = "বিভিন্ন সময়ে দূরদর্শী মহাপরিচালকগণের নেতৃত্বে এই বাহিনী আধুনিকায়নের পথে অগ্রসর হয়েছে। বিশেষ করে আধুনিক প্রযুক্তির সংযোজন, অগ্নি নির্ভাপণ গাড়ি ক্রয়ের মাধ্যমে উন্নত ফিনিশড সার্ভিস এবং আন্তর্জাতিক মানের প্রশিক্ষণ কেন্দ্রসমূহ নির্মাণ করা হয়েছে। তাদের অবদান বাহিনীকে একটি স্বয়ংসম্পূর্ণ বাহিনী হিসেবে গড়ে তুলেছে।",
                    contentEn = "Visionary leadership under successive Director Generals has modernized Bangladesh Fire Service. Crucial upgrades include computerized control systems, multipurpose fire fighting trucks, and world-class regional training academies."
                ),
                Chapter(
                    titleBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্স স্টেশনের শ্রেণিবিভাগ",
                    titleEn = "Classification of FSCD Stations",
                    contentBn = "জনবল, সরঞ্জাম ও গুরুত্ব অনুযায়ী ফায়ার স্টেশনগুলোকে প্রধানতঃ ৩টি শ্রেণিতে ভাগ করা হয়েছে:\n\n• 'এ' শ্রেণি (Class A): বিভাগীয় শহর ও বৃহৎ শিল্পাঞ্চল বেষ্টিত অত্যন্ত গুরুত্বপূর্ণ জোন।\n• 'বি' শ্রেণি (Class B): জেলা ও গুরুত্বপূর্ণ উপজেলা পর্যায়।\n• 'সি' শ্রেণি (Class C): অপেক্ষাকৃত ক্ষুদ্র উপজেলা বা বিশেষ অগ্রাধিকারপ্রাপ্ত স্টেশন বা রিমোট জোন।",
                    contentEn = "Stations are classified into three core grades based on personnel and equipment capacity:\n\n• Class A: High-priority zones covering divisional cities and major industrial zones.\n• Class B: District and important Upazila headquarters.\n• Class C: Scaled-down or priority remote territory stations."
                ),
                Chapter(
                    titleBn = "ফায়ার সার্ভিসের সাংগঠনিক কাঠামো",
                    titleEn = "Organizational Structure",
                    contentBn = "ফায়ার সার্ভিসের সাংগঠনিক শীর্ষে রয়েছেন সুরক্ষা সেবা বিভাগ (স্বরাষ্ট্র মন্ত্রণালয়) এবং অধিদপ্তরের মহাপরিচালক (DG)। এর অধীনে বিভাগীয় পরিচালক, উপ-পরিচালক, সহকারী পরিচালক, স্টেশনের দায়িত্বে স্টেশন অফিসার এবং মাঠপর্যায়ে লিডার ও ফায়ার ফাইটারগণ সরাসরি দায়িত্ব পালন করেন। এটি একটি সুশৃঙ্খল চেইন অব কমান্ড অনুসরণ করে।",
                    contentEn = "The command structure originates from the Security Services Division, Ministry of Home Affairs and the Director General (DG) of FSCD. Beneath them are Divisional Directors, Deputy Directors, Station Officers, Leaders, and active Firefighters following a strict chain of command."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 101,
                    questionBn = "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্সের মূলমন্ত্র কী?",
                    questionEn = "What is the motto of Bangladesh Fire Service & Civil Defense?",
                    optionsBn = listOf("গতি, সততা, ত্যাগ", "গতি, সেবা, ত্যাগ", "সেবা, নিষ্ঠা, শক্তি", "শৃঙ্খলা, গতি, লক্ষ্য"),
                    optionsEn = listOf("Speed, Honesty, Sacrifice", "Speed, Service, Sacrifice", "Service, Sincerity, Strength", "Discipline, Speed, Target"),
                    correctIndex = 1,
                    explanationBn = "ফায়ার সার্ভিসের মূলমন্ত্র হলো 'গতি, সেবা, ত্যাগ'।",
                    explanationEn = "The official motto of FSCD is 'Speed, Service, Sacrifice'."
                ),
                QuizQuestion(
                    id = 102,
                    questionBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্স কোন মন্ত্রণালয়ের অধীনে কাজ করে?",
                    questionEn = "Under which ministry does FSCD operate?",
                    optionsBn = listOf("দুর্যোগ ব্যবস্থাপনা ও ত্রাণ মন্ত্রণালয়", "প্রতিরক্ষা মন্ত্রণালয়", "স্বরাষ্ট্র মন্ত্রণালয়", "স্থানীয় সরকার মন্ত্রণালয়"),
                    optionsEn = listOf("Ministry of Disaster Management", "Ministry of Defence", "Ministry of Home Affairs", "Ministry of Local Government"),
                    correctIndex = 2,
                    explanationBn = "এটি স্বরাষ্ট্র মন্ত্রণালয়ের সুরক্ষা সেবা বিভাগের অধীনে পরিচালিত হয়।",
                    explanationEn = "It is operated under the Security Services Division of the Ministry of Home Affairs."
                ),
                QuizQuestion(
                    id = 103,
                    questionBn = "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্সের অফিশিয়াল প্রতিষ্ঠা দিবস কোনটি?",
                    questionEn = "Which is the official foundation day of Bangladesh FSCD?",
                    optionsBn = listOf("১লা জানুয়ারি", "১লা অক্টোবর", "৯ই এপ্রিল", "১৬ই ডিসেম্বর"),
                    optionsEn = listOf("January 1st", "October 1st", "April 9th", "December 16th"),
                    correctIndex = 2,
                    explanationBn = "১৯৮১ সালের ৯ এপ্রিল তিন বিভাগকে একীভূত করে বর্তমান রূপ গঠন করায় প্রতি বছর ৯ এপ্রিল প্রতিষ্ঠা দিবস পালিত হয়।",
                    explanationEn = "On April 9th, 1981, three departments were unified into FSCD, making it the official foundation day."
                ),
                QuizQuestion(
                    id = 104,
                    questionBn = "দ্বিতীয় বিশ্বযুদ্ধের সময় ১৯৪৩ সালের ১ জানুয়ারি বেঙ্গল ফায়ার সার্ভিস কার অধীনে যাত্রা শুরু করেছিল?",
                    questionEn = "Under which department did the Bengal Fire Service start on January 1st, 1943?",
                    optionsBn = listOf("এয়ার রেইড প্রিকশন্স (ARP) কমিটি", "বেঙ্গল পুলিশ", "কলকাতা কর্পোরেশন", "রয়েল এয়ার ফোর্স"),
                    optionsEn = listOf("Air Raid Precautions (ARP)", "Bengal Police", "Kolkata Corporation", "Royal Air Force"),
                    correctIndex = 0,
                    explanationBn = "১৯৪২ সালে এআরপি কমিটির অধীনে জরুরী প্রস্তুতি হিসেবে ফায়ার স্টেশন স্থাপনের মাধ্যমে ১৯৪৩ সালে বেঙ্গল ফায়ার সার্ভিস গঠিত হয়।",
                    explanationEn = "Bengal Fire Service was established under the Air Raid Precautions (ARP) committee in early 1943."
                ),
                QuizQuestion(
                    id = 105,
                    questionBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্স স্টেশনের মোট কয়টি শ্রেণি রয়েছে?",
                    questionEn = "How many classes of fire stations are there in Bangladesh?",
                    optionsBn = listOf("২টি", "৩টি", "৪টি", "৫টি"),
                    optionsEn = listOf("2 Classes", "3 Classes", "4 Classes", "5 Classes"),
                    correctIndex = 1,
                    explanationBn = "জনবল, সরঞ্জাম ও গুরুত্ব অনুযায়ী ফায়ার স্টেশনগুলোকে ৩টি মূল শ্রেণিতে ('এ', 'বি' ও 'সি') ভাগ করা হয়েছে।",
                    explanationEn = "Based on crew capacity and gear scale, stations are classified into 3 grades: A, B, and C."
                ),
                QuizQuestion(
                    id = 106,
                    questionBn = "মনোগ্রামে থাকা তিন ডানাবিশিষ্ট নোঙর কিসের প্রতীক হিসেবে ব্যবহৃত হয়?",
                    questionEn = "What does the three-wing anchor in the monogram represent?",
                    optionsBn = listOf("নৌবাহিনীর সাথে বন্ধুত্ব", "ত্রিমাত্রিক সাড়াদানের ক্ষমতা (জল, স্থল ও আকাশ)", "বাংলাদেশ জলসীমার পাহারা", "নৌ দুর্ঘটনায় শুধু সাহায্য"),
                    optionsEn = listOf("Friendship with Navy", "Three-dimensional response capability (air, water, land)", "Security of maritime borders", "Waterways assistance only"),
                    correctIndex = 1,
                    explanationBn = "তিন ডানাবিশিষ্ট নোঙর জলপথ, আকাশপথ ও স্থলপথের যেকোনো দুর্যোগে ত্রিমাত্রিক সাড়াদানের প্রতীক।",
                    explanationEn = "The three wings signify multi-terrain operational reach across roadways, airways, and waterways."
                ),
                QuizQuestion(
                    id = 107,
                    questionBn = "কোন ধরনের স্টেশনকে 'এ' শ্রেণিভুক্ত স্টেশন কোড দেওয়া হয়?",
                    questionEn = "Which stations are designated as 'Class A'?",
                    optionsBn = listOf("রিমোট উপজাতীয় স্টেশন", "বৃহৎ বা মাঝারি জেলা পর্যায়ের স্টেশন", "বিভাগীয় শহর ও বৃহৎ শিল্পাঞ্চল এলাকাভুক্ত স্টেশন", "সীমান্তবর্তী ফায়ার আউটপোস্ট"),
                    optionsEn = listOf("Remote tribal stations", "Medium district stations", "Divisional cities and major industrial zones", "Border outposts"),
                    correctIndex = 2,
                    explanationBn = "'এ' শ্রেণিভুক্ত স্টেশন হলো বিভাগীয় শহর ও বড় বড় শিল্পাঞ্চলের অত্যন্ত গুরুত্বপূর্ণ জোন।",
                    explanationEn = "Class A represents high-risk zones, such as divisional headquarters and heavy industrial sectors."
                ),
                QuizQuestion(
                    id = 108,
                    questionBn = "১৯৭৮ সালে কাজী আলাউদ্দিন রোডে সদর দপ্তরটি স্থানান্তরের পূর্বে ফায়ার সার্ভিসের প্রধান কার্যালয় কোথায় ছিল?",
                    questionEn = "Where was the fire service headquarters located before moving to Kazi Alauddin Road in 1978?",
                    optionsBn = listOf("মিরপুর", "সদরঘাট (বুড়িগঙ্গা তীরবর্তী)", "তেজগাঁও", "মোহাম্মদপুর"),
                    optionsEn = listOf("Mirpur", "Sadarghat (Simpson Road)", "Tejgaon", "Mohammadpur"),
                    correctIndex = 1,
                    explanationBn = "এর পূর্বে ফায়ার সার্ভিসের মূল সদর দপ্তর ছিল সদরঘাটের বুড়িগঙ্গা নদীর তীরে সিমসন রোডে অবস্থিত।",
                    explanationEn = "The administrative HQ was formerly situated beside Buriganga river at Simpson Road, Sadarghat."
                ),
                QuizQuestion(
                    id = 109,
                    questionBn = "১৯৭১ সালের ২৫ মার্চ কালরাতে পাকিস্তানি হানাদারদের বিরুদ্ধে প্রথম ব্যারিকেড কোথায় তৈরি করা হয়েছিল?",
                    questionEn = "Where was the first barrier set up against Pakistani forces on March 25, 1971?",
                    optionsBn = listOf("ঢাকা বিশ্ববিদ্যালয় গেট", "পলাশী-লালবাগ রোড (পলাশী ব্যারাক ফায়ার স্টেশন সংলগ্ন)", "সদরঘাট লঞ্চ ঘাট", "রমনা পার্ক"),
                    optionsEn = listOf("Dhaka University Gate", "Palashi-Lalbagh Road (near Palashi Barracks Fire Station)", "Sadarghat Launch Terminal", "Ramna Park"),
                    correctIndex = 1,
                    explanationBn = "পলাশী ব্যারাক ফায়ার স্টেশনের বীর অগ্নিসেনারা ২৫ মার্চ রাতে প্রথম পলাশী-লালবাগ রোডে গাছ কেটে ব্যারিকেড তৈরি করেছিলেন।",
                    explanationEn = "Firefighters of Palashi station blocked the Palashi-Lalbagh road to resist enemy advances."
                ),
                QuizQuestion(
                    id = 110,
                    questionBn = "পলাশী ব্যারাক ফায়ার স্টেশনে হামলার পর কতজন বীর অগ্নিসেনা স্বাধীনতা যুদ্ধে শহীদ হন?",
                    questionEn = "How many brave firefighters were martyred during the attack on Palashi Barracks Fire Station?",
                    optionsBn = listOf("৩ জন", "৬ জন", "১০ জন", "১৫ জন"),
                    optionsEn = listOf("3 officers", "6 soldiers", "10 personnel", "15 fighters"),
                    correctIndex = 1,
                    explanationBn = "হানাদার বাহিনীর বর্বর হামলায় পলাশী ফায়ার স্টেশনের ৬ জন বীর অগ্নিসেনা শহীদ হন।",
                    explanationEn = "A total of 6 heroic firefighters lost their lives at the Palashi station during the initial onslaught."
                ),
                QuizQuestion(
                    id = 111,
                    questionBn = "১৯৪৮ সালের ১ অক্টোবর ইস্ট পাকিস্তান ফায়র সার্ভিস ডাইরেক্টরেট কতটি ফায়ার স্টেশন নিয়ে গঠিত হয়েছিল?",
                    questionEn = "With how many fire stations did the East Pakistan Fire Service begin on October 1st, 1948?",
                    optionsBn = listOf("১০টি স্টেশন ও ৩টি নৌ স্টেশন", "১৫টি স্টেশন ও ১টি নৌ স্টেশন", "২৬টি স্টেশন ও ৪টি নৌ স্টেশন", "৫০টি স্টেশন ও ১০টি নৌ স্টেশন"),
                    optionsEn = listOf("10 stations & 3 river stations", "15 stations & 1 river station", "26 stations & 4 river stations", "50 stations & 10 river stations"),
                    correctIndex = 2,
                    explanationBn = "১৯৪৮ সালে পূর্ব পাকিস্তান ফায়ার সার্ভিস ২৬টি ফায়ার স্টেশন এবং ৪টি নৌ স্টেশন নিয়ে তার প্রথম অফিসিয়াল যাত্রা শুরু করে।",
                    explanationEn = "The directorate began operations with 26 standard and 4 marine fire stations in 1948."
                ),
                QuizQuestion(
                    id = 112,
                    questionBn = "ইস্ট পাকিস্তান ফায়ার সার্ভিস ডাইরেক্টরেটের প্রথম পরিচালক হিসেবে দায়িত্ব নেওয়া পি. জে. হোসেন পূর্বে কোন ফায়ার ব্রিগেডের কর্মকর্তা ছিলেন?",
                    questionEn = "P. J. Hossain, the first Director of East Pakistan Fire Service, previously served in which fire brigade?",
                    optionsBn = listOf("বেঙ্গল ফায়ার ইউনিট", "কলকাতা ফায়ার ব্রিগেড", "লন্ডন ফায়ার সার্ভিস", "বোম্বে ফায়ার রেসকিউ"),
                    optionsEn = listOf("Bengal Fire Unit", "Kolkata Fire Brigade", "London Fire Service", "Bombay Fire Rescue"),
                    correctIndex = 1,
                    explanationBn = "কলকাতা ফায়ার ব্রিগেডের অবসরপ্রাপ্ত দেশপ্রেমিক কর্মকর্তা পি. জে. হোসেন পাকিস্তান বিভক্তির পর প্রথম পরিচালক হন।",
                    explanationEn = "He was a veteran officer who brought immense experience from the Kolkata Fire Brigade."
                ),
                QuizQuestion(
                    id = 113,
                    questionBn = "কোন তিনটি বিভাগকে একীভূত করে বর্তমান পূর্ণাঙ্গ 'ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তর' গঠিত হয়?",
                    questionEn = "Which three departments merged to form the integrated FSCD department?",
                    optionsBn = listOf("সেনাবাহিনী, নৌবাহিনী ও বিমানবাহিনী রেসকিউ উইং", "ফায়ার সার্ভিস, সিভিল ডিফেন্স এবং সওজ (R&H) রেসকিউ বিভাগ", "পুলিশ ফোয়ারা স্কোয়াড, আনসার ব্যাটালিয়ন ও সিভিল উইং", "রেড ক্রিসেন্ট, ফায়ার রেসকিউ ও পাবলিক সেфটি"),
                    optionsEn = listOf("Army, Navy, and Airforce rescue wings", "Fire Service, Civil Defense, and R&H Rescue department", "Police squad, Ansar battalion, and Civil wing", "Red Crescent, Fire Rescue, and Public Safety"),
                    correctIndex = 1,
                    explanationBn = "১৯৮১ সালের ৯ এপ্রিল ফায়ার সার্ভিস, সিভিল ডিফেন্স এবং সড়ক ও জনপথ বিভাগের উদ্ধার উইংকে একত্রিত করা হয়।",
                    explanationEn = "The departments of Fire Service, Civil Defense, and Roads & Highways rescue wing were integrated."
                ),
                QuizQuestion(
                    id = 114,
                    questionBn = "মনোগ্রামে আড়াআড়িভাবে রাখা ঐতিহ্যবাহী অগ্নি নির্বাপক কুঠার (Crossed Axes) কিসের প্রতীক?",
                    questionEn = "What do the crossed axes represent in the official monogram?",
                    optionsBn = listOf("বন কাটা ও রাস্তা পরিষ্কারের উপকরণ", "মাঠপর্যায়ে উদ্ধার অভিযানের ঐতিহ্যবাহী ও প্রধান হাতিয়ার", "স্টেশনের ঐতিহ্যবাহী সাজসজ্জা", "শান্তি ও শৃঙ্খলার প্রতীক"),
                    optionsEn = listOf("Forest clearing gear", "Traditional and primary tool for field rescue", "Traditional station decoration", "Symbol of peace and order"),
                    correctIndex = 1,
                    explanationBn = "আড়াআড়ি কুঠার মাঠপর্যায়ে ফায়ার ফাইটারদের উদ্ধার অভিযানের প্রধান ও ঐতিহ্যবাহী হাতিয়ার নির্দেশ করে।",
                    explanationEn = "The axes stand for the hands-on rescue and extraction operations performed at critical scenes."
                ),
                QuizQuestion(
                    id = 115,
                    questionBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্স অধিদপ্তরের চেইন অব কমান্ডের সর্বোচ্চ পদে কে দায়িত্ব পালন করেন?",
                    questionEn = "Who holds the highest active leadership rank in the FSCD directory structure?",
                    optionsBn = listOf("সুরক্ষা সেবা সচিব", "স্বরাষ্ট্রমন্ত্রী", "মহাপরিচালক (Director General)", "বিভাগীয় ফায়ার পরিচালক"),
                    optionsEn = listOf("Secretary of Security", "Minister of Home Affairs", "Director General", "Divisional Fire Director"),
                    correctIndex = 2,
                    explanationBn = "অধিদপ্তরের চেইনের শীর্ষে সব কার্যক্রম তদারকি ও পরিচালনার জন্য মহাপরিচালক (DG) দায়িত্ব পালন করেন।",
                    explanationEn = "The Director General coordinates and commands the entire service directory across Bangladesh."
                )
            )
        ),
        TrainingModule(
            id = 2,
            titleBn = "অগ্নি বিজ্ঞান ও আগুন নিয়ন্ত্রণ",
            titleEn = "Fire Science & Control",
            icon = "local_fire_department",
            descriptionBn = "আগুনের বৈজ্ঞানিক ব্যাখ্যা, প্রকারভেদ, শিখা ও ধোঁয়ার রঙের গুরুত্ব এবং রাসায়নিক আগুন দমনের সঠিক কৌশলসমূহ।",
            descriptionEn = "Scientific explanation of fire, chemical classification, significance of smoke colors, and chemical hazard control.",
            chapters = listOf(
                Chapter(
                    titleBn = "আগুন কী ও আগুনের স্তর",
                    titleEn = "What is Fire & Combustion Stages",
                    contentBn = """আগুন কি?
আগুন হলো প্রজ্জলনশীল পদার্থের রাসায়নিক বিক্রিয়ার ফলস্বরূপ, যা প্রধানত বাতাসের মধ্যকার অক্সিজেন এবং বিভিন্ন ধরণের দাহ্যবস্তুর মধ্যে সংঘটিত হয়। এর ফলে আলো, শিখা ও তাপের উৎপত্তি হয়।

আগুন জ্বলতে তিনটি উপাদান প্রয়োজন হয়:
• দাহ্যবস্তু (Fuel)
• অক্সিজেন (Oxygen)
• পরিমিত তাপ (Heat)
এই তিনটি উপাদানকে ফায়ার ট্রায়াঙ্গেল (Fire Triangle) বলা হয়।

অবিচ্ছিন্ন রাসায়নিক বিক্রিয়া (Chain Reaction):
অপর দিকে শুধু ফায়ার ট্রায়াঙ্গেল হলেই আগুন জ্বলবে না যদি না এই তিনটি উপাদানের মধ্যে অবিচ্ছিন্ন রাসায়নিক বিক্রিয়া (Chain Reaction) ঘটে। আগুনের তিনটি উপাদান ও রাসায়নিক বিক্রিয়া—এই চারটি উপাদানকে একসাথে ফায়ার টেট্রাহেড্রন (Fire Tetrahedron) বা ফায়ার ডায়মন্ড (Fire Diamond) বলা হয়।

আগুনের স্তর (Stages of Fire):
আগুনের স্তর হলো ৪ টি। মূলত তাপ উৎপাদনের হার যত বেশি হবে ও অক্সিজেনের সরবরাহ পাওয়া যাবে, ততই আগুনের স্তর বাড়তে থাকবে।

১. ইনসিপিয়েন্ট (Incipient):
দাহ্যবস্তু ইগনেশন তাপমাত্রায় পৌঁছে যায়। আগুন জ্বলতে শুরু করে। ধোঁয়া ও তাপের পরিমাণ কম থাকে।

২. গ্রোথ (Growth):
দাহ্যবস্তু পুড়তে থাকে, প্রচুর তাপ ও ধোঁয়া তৈরি করে। এই স্তরে ফ্ল্যাশওভার (Flashover) হয়ে থাকে।

৩. ফুল্লি ডেভেলপড (Fully Developed):
বেশিরভাগ দাহ্যবস্তু পুড়ে যায় ও সর্বোচ্চ পরিমাণে তাপ উৎপাদন করে।

৪. ডিকে (Decay):
ধীরে ধীরে তাপ উৎপাদন কমতে থাকে। দাহ্যবস্তু পুড়ে ছাই হতে থাকে। এই স্তরে ব্যাকড্রাফট (Backdraft) ঘটতে পারে।""".trimIndent(),
                    contentEn = """What is Fire?
Fire is the result of a chemical reaction of combustible materials, taking place mainly between oxygen in the air and various flammable fuels. This reaction produces light, flames, and heat.

Three elements are required for a fire to burn:
• Fuel (combustible materials)
• Oxygen
• Heat (sufficient ignition temperature)
These three elements are known as the Fire Triangle.

Continuous Chemical Chain Reaction (Chain Reaction):
On the other hand, a fire won't sustain on a Fire Triangle alone unless an uninterrupted chemical chain reaction occurs between these three elements. The three fire elements plus the chain reaction are collectively called the Fire Tetrahedron or Fire Diamond.

Stages of Fire:
There are 4 main stages of fire. As the heat release rate increases and more oxygen becomes available, the fire progresses through these stages:

1. Incipient Stage:
The fuel reaches its ignition temperature, and the fire begins to burn. At this level, smoke and heat output remains very low.

2. Growth Stage:
Combustion expands as more fuel catches fire, generating substantial heat and smoke. Flashovers typically occur during this stage.

3. Fully Developed Stage:
Most combustible materials are on fire, producing the maximum structural thermal energy and peak heat release rate.

4. Decay Stage:
Heat production gradually drops as the fuel supply depletes, leaving ashes. Dangerous phenomena like Backdrafts can occur in this stage.""".trimIndent()
                ),
                Chapter(
                    titleBn = "আগুনের শ্রেণি বিন্যাস",
                    titleEn = "Classification of Fire",
                    contentBn = """দাহ্যবস্তুর উপর ভিত্তি করে আগুনকে ৬টি শ্রেণিতে বিভক্ত করা হয়েছে:

১. শ্রেণি 'এ' বা কঠিন পদার্থের আগুন (Class A):
• বিবরণ: যে সকল দাহ্যবস্তুর আকার, আয়তন, ওজন আছে এবং যা পুড়ে যাওয়ার পর অঙ্গারের সৃষ্টি হয় সেগুলি হচ্ছে কঠিন পদার্থ। যেমন- কাঠ, কাপড়, তুলা, পাট, কাগজ, বাঁশ, প্লাস্টিক ইত্যাদি।
• নির্বাপণ পদ্ধতি: এই শ্রেণির আগুন নির্বাপণের অন্যতম প্রধান মাধ্যম পানি। ছোট অবস্থায় ওয়াটার টাইপ বা ড্রাই কেমিক্যাল পাউডার (এবিসি টাইপ) ফায়ার এক্সটিংগুইসার ব্যবহার করে নির্বাপণ করা যাবে।

২. শ্রেণি 'বি' বা তরল পদার্থের আগুন (Class B):
• বিবরণ: তরল দাহ্যবস্তু যেমন- পেট্রোল, অকটেন, ডিজেল, কেরোসিন, তারপিন, বার্নিশ, স্পিরিট ইত্যাদির আগুন।
• নির্বাপণ পদ্ধতি: এ আগুন নির্বাপণের সবচেয়ে উত্তম মাধ্যম ফোম (Foam) ব্যবহার করা। এছাড়া ড্রাই কেমিক্যাল পাউডার (এবিসি টাইপ) ফায়ার এক্সটিংগুইসারও অত্যন্ত কার্যকর।

৩. শ্রেণি 'সি' বা গ্যাসীয় পদার্থের আগুন (Class C):
• বিবরণ: গ্যাসীয় পদার্থের আগুন যেমন- মিথেন, প্রোপেন, বিউটেন, হাইড্রোজেন, এসিটিলিন, অক্সি এসিটিলিন, এলপিজি (LPG) ইত্যাদি।
• নির্বাপণ পদ্ধতি: গ্যাস নিয়ন্ত্রণে প্রথম কাজ হলো মূল রাইজার বা সংলগ্ন সিলিন্ডারের রেগুলেটর বন্ধ করা। অক্সিজেনের প্রবাহ বন্ধ করতে ভিজা চট, কম্বল বা চটের বস্তা পেঁচিয়ে দেয়া যেতে পারে। এছাড়া সিওটু (CO2) বা ড্রাই কেমিক্যাল পাউডার ব্যবহার করা যায়।

৪. শ্রেণি 'ডি' বা ধাতব পদার্থের আগুন (Class D):
• বিবরণ: সোডিয়াম, পটাশিয়াম, ইউরেনিয়াম, লিথিয়াম, ম্যাগনেশিয়াম, টাইটানিয়াম ইত্যাদি সচরাচর কম্বাস্টিবল (Combustible) ধাতব পদার্থের আগুন।
• নির্বাপণ পদ্ধতি: এই আগুনের সর্বোত্তম মাধ্যম 'ডি টাইপ' ড্রাই কেমিক্যাল পাউডার (যেমন- TEC, TEF, TBM)। এই বিশেষ পাউডার ধাতব বস্তুর ওপর আস্তরণ তৈরি করে অক্সিজেন আটকে দেয় ও তাপ শোষণ করে। সতর্কবাণী: মেটালের আগুনে কখনো পানি ব্যবহার করা যাবে না।

৫. শ্রেণি 'ই' বা বিদ্যুৎ ও বৈদ্যুতিক সরঞ্জামাদির আগুন (Class E):
• বিবরণ: কম্পিউটার, টেলিভিশন, রেফ্রিজারেটর, এয়ার কন্ডিশন, ওভেন, হিটার ইত্যাদি বৈদ্যুতিক সরঞ্জামাদি বা এর মাধ্যমে সংঘটিত অগ্নিকাণ্ড।
• নির্বাপণ পদ্ধতি: প্রথম কাজ প্রধান বিদ্যুৎ সুইচ বন্ধ করা। এরপর সর্বোত্তম মাধ্যম সিওটু (CO2) বা ড্রাই কেমিক্যাল পাউডার ফায়ার এক্সটিংগুইসার ব্যবহার করা। মনে রাখবেন, বিদ্যুৎ সংযোগ বিচ্ছিন্ন না করা পর্যন্ত পানি ব্যবহার করা অত্যন্ত বিপজ্জনক।

৬. শ্রেণি 'এফ' বা ভোজ্যতেল ও চর্বিজাতীয় পদার্থের আগুন (Class F):
• বিবরণ: খাদ্য তৈরিতে ব্যবহৃত উদ্ভিজ্জাত ও প্রাণিজ তেল বা চর্বি জাতীয় পদার্থ (সয়াবিন তেল, সরিষার তেল, সূর্যমুখী তেল, ডালডা ইত্যাদি)। রেস্টুরেন্ট বা রান্নাঘরে এ ধরণের আগুন বেশি ঘটে।
• নির্বাপণ পদ্ধতি: 'ওয়েট কেমিক্যাল' (Wet Chemical - পটাশিয়াম কার্বোনেট বেজড) এক্সটিংগুইসার সবচেয়ে উত্তম মাধ্যম। এটি স্প্রে আকারে প্রয়োগ করে আগুন শীতল করে। এছাড়াও ভেজা ভেজা মোটা চট/বস্তা বা ফায়ার ব্ল্যাঙ্কেট দিয়ে ঢেকে অক্সিজেন কেটে নির্বাপণ করা যায়।""".trimIndent(),
                    contentEn = """Fires are classified into 6 main classes based on the type of burning fuel or material:

1. Class A: Ordinary Combustible Solids
• Materials: Wood, paper, clothing, cotton, jute, bamboo, plastics etc.
• Extinguishing: Water is the primary medium. Can be controlled with water-based or dry chemical powder (ABC-type) extinguishers.

2. Class B: Flammable Liquids
• Materials: Gasoline, octane, diesel, kerosene, turpentine, varnish, spirit etc.
• Extinguishing: Foam is the most effective extinguishing agent. Dry chemical powder (ABC-type) is also highly recommended.

3. Class C: Combustible Gases
• Materials: Methane, propane, butane, hydrogen, acetylene, LPG, CNG etc.
• Extinguishing: The first priority is to shut off the gas valve or regulator. Smother with a wet gunny bag or blanket to cut off oxygen. CO2 or Dry Chemical Powder can be applied.

4. Class D: Combustible Metals
• Materials: Sodium, potassium, lithium, uranium, magnesium, titanium etc.
• Extinguishing: Must use specialized D-type Dry Chemical Powder (such as TEC, TEF, TBM). It forms a crust over the metal, absorbing heat and cutting off air. Warning: Never use water on metal fires!

5. Class E: Electrical Fires
• Materials: Computers, TVs, refrigerators, air conditioners, heaters, high-voltage circuits etc.
• Extinguishing: Turn off the main electrical breaker first. CO2 or Dry Chemical Powder are the premier agents. Warning: Water is conductive and extremely hazardous on live electrical fire!

6. Class F: Cooking Oils and Fats
• Materials: Vegetable oils, animal fats, sunflower oil, mustard oil, soybean oil, lard in commercial kitchens or restaurants.
• Extinguishing: 'Wet Chemical' (potassium carbonate based) extinguisher is the best tool, applied as a fine cooling spray. Alternatively, smother using a fire blanket or a thick damp cloth/gunny bag."""
                ),
                Chapter(
                    titleBn = "অগ্নি নির্বাপণ পদ্ধতি",
                    titleEn = "Methods of Extinguishment",
                    contentBn = """অগ্নি নির্বাপণ পদ্ধতি:
অগ্নি প্রযুক্তি বিদ্যায় অগ্নি নির্বাপণের ৪টি পদ্ধতি রয়েছে। ফায়ার টেট্রাহেড্রন এর ৪টি বাহু—অক্সিজেন, দাহ্যবস্তু, তাপ ও বিরতিহীন রাসায়নিক বিক্রিয়ায় প্রতিবন্ধকতা সৃষ্টি করে আগুন নির্বাপণ করা যায়।

ফায়ার টেট্রাহেড্রন এর ৪টি বাহুকে বিচ্ছিন্ন করার ৪টি পদ্ধতি নিচে বিস্তারিত আলোচনা করা হলো:

১. স্মুদারিং বা অক্সিজেন সীমিতকরণ (Smothering):
• বিবরণ: প্রজ্জ্বলনের জন্য অক্সিজেন অপরিহার্য। পরিপূর্ণ অগ্নি প্রজ্জ্বলনের জন্য বাতাসে ন্যূনতম ১৬% অক্সিজেন থাকতে হবে। সাধারণত আমাদের চারপাশের বাতাসে ২০.৯৩% অক্সিজেন বিদ্যমান থাকে। প্রজ্জ্বলন ক্ষেত্রে অক্সিজেনের পরিমাণ কমিয়ে অগ্নি নির্বাপণ করার পদ্ধতিকে স্মুদারিং বলা হয়। 
• প্রয়োগ: আগুনকে ভেজা মোটা বস্তা, চট, ফায়ার ব্ল্যাঙ্কেট দিয়ে চেপে ধরা, অথবা কার্বন ডাই অক্সাইড (CO2) গ্যাস বা রাসায়নিক ফোম ব্যবহার করে বাতাসের অক্সিজেন উপাদান থেকে আগুনকে সম্পূর্ণ আলাদা করে দেওয়া।

২. কুলিং বা তাপ সীমিতকরণ (Cooling):
• বিবরণ: নির্বাপণের এই নীতি অনুসরণ করে আগুন থেকে দ্রুত তাপ অপসারণের ব্যবস্থা গ্রহণ করতে হয়। তাপ প্রজ্জ্বলন প্রক্রিয়ায় যতটুকু আবশ্যক, তাপমাত্রা কমিয়ে তার চেয়ে নিচে নামিয়ে আনা সম্ভব হলে আগুন সাথে সাথে নিভে যায়।
• প্রয়োগ: প্রজ্জ্বলন সীমার নিচ পর্যন্ত তাপমাত্রা নামাতে প্রচুর জলকণা বা পানি সবচেয়ে বেশি সহায়ক ভূমিকা পালন করে। পানি স্প্রে করার মাধ্যমে আগুন থেকে দ্রুত তাপ নিষ্কাশন করে আগুন নিভিয়ে ফেলা হয়।

৩. স্টারভেশন বা দাহ্যবস্তু সীমিতকরণ (Starvation):
• বিবরণ: জ্বালানি বা দাহ্য পদার্থ সীমিত করার মাধ্যমে আগুন নেভানো। আগুন টিকিয়ে রাখতে দাহ্যবস্তু অত্যাবশ্যক, তাই দাহ্যবস্তু কেটে ফেলার পদ্ধতিকে স্টারভেশন বা অনাহার বলা হয়।
• দাহ্যবস্তু সীমিত করার বিশেষ দুটি প্রধান ব্যবস্থা:
(ক) আগুনের নিকট হতে অক্ষত বা অবশিষ্ট দাহ্যবস্তু সরিয়ে নেওয়া, অথবা
(খ) জ্বলন্ত দাহ্যবস্তুকে মূল দাহ্যবস্তুর স্তূপ বা নিকট হতে দূরে সরিয়ে নেওয়া।
• অন্য পদ্ধতি: এছাড়াও স্টারভেশনের আরও একটি অন্যতম কৌশল হলো বিশাল আকারে জ্বলতে থাকা আগুনকে ছোট ছোট ভাগে বা খণ্ডে খণ্ডে বিভক্ত করে আগুন নির্বাপণ করা।

৪. পয়জনিং দ্যা ফ্লেম বা রাসায়নিক বিক্রিয়ার যোগসূত্র বিচ্ছিন্নকরণ (Poisoning the Flame):
• বিবরণ: শুধু তাপ, অক্সিজেন ও দাহ্যবস্তু থাকলেই আগুন জ্বলবে না যদি না এদের মধ্যে অবিচ্ছিন্ন চেইন রিঅ্যাকশন বা বিরতিহীন রাসায়নিক বিক্রিয়া ঘটে। অবিচ্ছিন্ন যোগসূত্রকে বিচ্ছিন্ন করা মানে হচ্ছে প্রজ্জ্বলনের রাসায়নিক বিক্রিয়ায় বাধার সৃষ্টি করা। যে বিশেষ বৈজ্ঞানিক প্রক্রিয়ায় রাসায়নিক বিক্রিয়ায় বাধা সৃষ্টি করা হয় তাকে সাধারণত পয়জনিং দ্যা ফ্লেম বলা হয়।
• প্রয়োগ: এই চেইন বিক্রিয়া ভাঙার জন্য ড্রাই কেমিক্যাল পাউডার (DCP) যেমন পাইরোজেন, হ্যালন বা বিশেষ গ্যাসীয় অগ্নি নির্বাপণ উপাদান সরাসরি শিখায় প্রক্ষেপ করা হয়, যা রাসায়নিক বন্ধনী ভেঙে আগুন নিভিয়ে দেয়।""".trimIndent(),
                    contentEn = """Methods of Extinguishment:
In fire protection science, there are 4 main methods used to extinguishment fires. By breaking or disrupting any of the 4 elements of the Fire Tetrahedron — Oxygen, Fuel, Heat, and the Uninterrupted Chemical Chain Reaction — a fire can be successfully put out.

The 4 primary tactical methods to disrupt the Fire Tetrahedron are described below:

1. Smothering (Oxygen Deprivation):
• Concept: Oxygen is vital to support combustion. For active flame propagation to exist, there must be at least 16% oxygen in the environment (compared to normal air which holds 20.93% oxygen). Minimizing the oxygen content around the flame to stifle combustion is called Smothering.
• Application: This is achieved by draping the base of the fire with heavy wet textiles, sand, fire blankets, or by generating carbon dioxide (CO2) gas/foam clouds to displace air.

2. Cooling (Heat Release Suppression):
• Concept: This strategy targets the thermal energy element. By extracting heat rapidly from the burning material and lowering its temperature below its specific flashpoint or ignition threshold, the chemical combustion fails to sustain itself and collapses.
• Application: Water is the most effective heat sink due to its high latent heat of vaporization. Deploying water sprays or fog patterns cools the combustion surface below safe ignition parameters.

3. Starvation (Fuel Deprivation):
• Concept: Cutting off or depleting fuel supplies stands as the Starvation tactic. Fire needs fuel to survive; removing combustible factors effectively starves the fire.
• Two standard practices for fuel limitation:
(a) Removing unburnt materials directly from the hazard's path of advance.
(b) Moving the burning material away from surrounding fuel loads.
• Sub-Method: Breaking large structural fires into physically smaller, isolated patches is another classic execution of starvation.

4. Poisoning the Flame (Uninterrupted Chain Breaking):
• Concept: Active fires require a self-sustaining exothermic chain reaction. Disrupting this reaction loop is termed Poisoning the Flame. It implies altering compound conversions in active flame zones.
• Application: Discharging Dry Chemical Powders (DCP) or Halocarbon clean agents directly into the flame interferes chemically with molecular combustion radicals, instantly arresting the flame propagation."""
                ),
                Chapter(
                    titleBn = "অগ্নি শিখা ও ধোঁয়ার রং",
                    titleEn = "Flame and Smoke Colors",
                    contentBn = "ধোঁয়ার রং ও অগ্নিশিখা দেখে দাহ্য বস্তুর ধরণ চেনা যায়, যা রণকৌশল নির্ধারণে অত্যন্ত সাহায্য করে:\n\n• সাদা/হালকা ধুসর ধোঁয়া: কাঠ, কাগজ বা স্বাভাবিক দাহ্য পদার্থের দহন নির্দেশ করে।\n• ঘন কালো ধোঁয়া: পেট্রোলিয়াম, পিচ, টায়ার বা প্লাস্টিক জাতীয় উপাদানের দহন।\n• হলুদ অথবা সবুজ শিখা: তামা বা বিশেষ রাসায়নিক কেমিক্যালের দহন এবং তীব্র বিষাক্ত গ্যাসের উপস্থিতি প্রকাশ করে।",
                    contentEn = "Flame color and smoke density act as critical indicators of burning fuels:\n\n• White/Light Grey Smoke: Suggests ordinary items like wood, dry paper, and vegetation.\n• Heavy Black/Dark Smoke: Indicates oil, petroleum, rubber tires, or high-density plastics.\n• Yellow/Bluish/Greenish Flame: Warns of specialized chemicals or toxic gas combustion."
                ),
                Chapter(
                    titleBn = "বিভিন্ন গ্যাস/এসিডের পরিচিতি ও অগ্নি নির্বাপণ পদ্ধতি",
                    titleEn = "Gases/Acids & Extinguishing Methods",
                    contentBn = "রসায়নিক কারখানায় আগুন লাগলে পানি ব্যবহারে সাবধানে থাকতে হবে:\n• বিষাক্ত গ্যাস (অ্যামোনিয়া, ক্লোরিন): দমনে পানির কুয়াশা (Water Fog) বা ড্রাই কেমিক্যাল পাউডার (DCP) ব্যবহার করতে হবে।\n• সালফিউরিক বা নাইট্রিক এসিড: সরাসরি পানি দিলে তীব্র রাসায়নিক উত্তাপ বের হয়ে দুর্ঘটনা বৃদ্ধি পায়। এখানে ফোম বা বিশেষ ধূলিকণাবৃত ডাস্ট বা কেমিক্যাল পাউডার প্রলেপ দেওয়া নিরাপদ।",
                    contentEn = "Chemical and acid incidents demand high safety compliance:\n• Ammonia/Chlorine Leaks: Use specialized water fog or Dry Chemical Powder (DCP) to absorb toxic clouds.\n• Concentrated Acid (Sulfuric/Nitric): Avoid direct high-pressure water streams to prevent violent boiling and splashing; use special neutralizing foam barriers."
                ),
                Chapter(
                    titleBn = "কেমিক্যাল ও ফায়ার স্যুট",
                    titleEn = "Chemical and Fire Suits",
                    contentBn = "রাসায়নিক ও মারাত্মক উত্তাপে সাড়াদানের জন্য বিশেষ দুই ধরণের ফায়ার স্যুট ব্যবহার করা হয়:\n\n১. ফায়ার প্রক্সিমিটি স্যুট (Fire Proximity Suit): অ্যালুমিনাইজড ফাইবার দিয়ে তৈরি, যা ১০০০ ডিগ্রি সেলসিয়াসের বেশি বিকিরণ তাপ সহ্য করতে পারে।\n২. কেমিক্যাল বা হ্যাজম্যাট স্যুট (Hazmat Suit): এটি সম্পূর্ণ সিল করা থাকে যা ক্ষতিকর এসিড, ক্লোরিন গ্যাস বা বিষাক্ত বায়ুর হাত থেকে উদ্ধারকারীকে সুরক্ষা প্রদান করে।",
                    contentEn = "Extreme hazard situations require heavily rated specialized fire suits:\n\n1. Fire Proximity/Entry Suit: Aluminized thermal composite fabric resisting radiant emissions over 1000°C.\n2. Hazmat/Chemical Protective Suit: Airtight heavy rubberized suits blocking skin and lung contact with corrosive acids and toxic gases."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 201,
                    questionBn = "বৈদ্যুতিক আগুনে কোন ধরনের নির্বাপক ব্যবহার করা উচিত?",
                    questionEn = "Which type of extinguisher should be used for electrical fires?",
                    optionsBn = listOf("পানি (Water)", "ফোম (Foam)", "কার্বন ডাই অক্সাইড (CO2)", "সবগুলোই"),
                    optionsEn = listOf("Water", "Foam", "Carbon Dioxide (CO2)", "All of these"),
                    correctIndex = 2,
                    explanationBn = "বৈদ্যুতিক পরিবাহিতার সুবাদে পানি বা ফোম ব্যবহার করলে শক লাগার ভয় থাকে। তাই CO2 বা DCP ব্যবহার করা আবশ্যক।",
                    explanationEn = "Water and foam conduct electricity. Therefore, CO2 or DCP is mandatory to prevent electrical shock."
                ),
                QuizQuestion(
                    id = 202,
                    questionBn = "আগুনের ত্রিভুজে কোন তিনটি উপাদান থাকে?",
                    questionEn = "Which three elements form the Fire Triangle?",
                    optionsBn = listOf("অক্সিজেন, জ্বালানি, নাইট্রোজেন", "অক্সিজেন, জ্বালানি, তাপ", "কার্বন, হাইড্রোজেন, তাপ", "জ্বালানি, কার্বন, অক্সিজেন"),
                    optionsEn = listOf("Oxygen, Fuel, Nitrogen", "Oxygen, Fuel, Heat", "Carbon, Hydrogen, Heat", "Fuel, Carbon, Oxygen"),
                    correctIndex = 1,
                    explanationBn = "অক্সিজেন, জ্বালানি এবং পর্যাপ্ত উত্তাপ মিললেই কেবল আগুন জ্বলা সম্ভব।",
                    explanationEn = "Oxygen, Fuel, and Heat are the three indispensable components of the Fire Triangle."
                ),
                QuizQuestion(
                    id = 203,
                    questionBn = "কাঠ, কাগজ, টেক্সটাইল বা সাধারণ আবর্জনা থেকে সৃষ্ট আগুন কোন শ্রেণির (Class) অন্তর্ভুক্ত?",
                    questionEn = "Fires involving solid combustibles like wood, paper, and rubbish belong to which class?",
                    optionsBn = listOf("ক্লাস 'এ' (Class A)", "ক্লাস 'বি' (Class B)", "ক্লাস 'সি' (Class C)", "ক্লাস 'ডি' (Class D)"),
                    optionsEn = listOf("Class A", "Class B", "Class C", "Class D"),
                    correctIndex = 0,
                    explanationBn = "সাধারণ কঠিন पदार्थজনিত কারণে উৎপন্ন আগুনকে ক্লাস 'এ' শ্রেণিভুক্ত করা হয়, যা জল বা শীতলীকরণ দ্বারা নিয়ন্ত্রণে আসে।",
                    explanationEn = "Class A fires involve ordinary organic solids easily cooled down by running water streams."
                ),
                QuizQuestion(
                    id = 204,
                    questionBn = "পেট্রোল, অকটেন, তেল ও লুব্রিকেন্ট জাতীয় দাহ্য তরলের আগুনকে কোন ক্লাসের অন্তর্ভুক্ত করা হয়?",
                    questionEn = "Fires involving combustible liquids like petrol, octane, and diesel belong to which class?",
                    optionsBn = listOf("ক্লাস 'এ' (Class A)", "ক্লাস 'বি' (Class B)", "ক্লাস 'ডি' (Class D)", "ক্লাস 'কে' (Class K)"),
                    optionsEn = listOf("Class A", "Class B", "Class D", "Class K"),
                    correctIndex = 1,
                    explanationBn = "দাহ্য তরলের আগুন ক্লাস 'বি' শ্রেণির। এটি নেভাতে ফোম বা শুকনো পাউডার সর্বোত্তম কাজ করে।",
                    explanationEn = "Class B fires involve liquid fuels. Oxygen cutting (Smothering) via foam or powder is highly recommended."
                ),
                QuizQuestion(
                    id = 205,
                    questionBn = "রান্নাঘরের খাবার তেল, চর্বি বা ঘি এর আগুন কোন প্রকার ফায়ার ক্লাসের অন্তর্গত?",
                    questionEn = "Cooking oil, fat, and grease fires in kitchens are classified under which class?",
                    optionsBn = listOf("ক্লাস 'এ' (Class A)", "ক্লাস 'বি' (Class B)", "ক্লাস 'সি' (Class C)", "ক্লাস 'কে' বা এফ (Class K / F)"),
                    optionsEn = listOf("Class A", "Class B", "Class C", "Class K / F"),
                    correctIndex = 3,
                    explanationBn = "রান্নাঘরের তরল চর্বির তীব্র উত্তাপ দমনের জন্য ক্লাস 'কে' বা এফ ফায়ার এক্সটিংগুইশার (যেমন ভেজা কেমিক্যাল) আবশ্যক।",
                    explanationEn = "Class K (US) or Class F (UK/BD) covers fast cooking media, tackled using Wet Chemical solutions."
                ),
                QuizQuestion(
                    id = 206,
                    questionBn = "আগুনের উপাদান থেকে অক্সিজেন অবরুদ্ধ করে আগুন দমনের পদ্ধতিকে কী বলা হয়?",
                    questionEn = "What is the method of extinguishing a fire by capping or removing oxygen called?",
                    optionsBn = listOf("কুলিং বা শীতলীকরণ (Cooling)", "স্মাদারিং বা অক্সিজেন অপসারণ (Smothering)", "স্টারভিং বা অনাহার পদ্ধতি (Starving)", "শিকল ভাঙা ক্যাটালিস্ট"),
                    optionsEn = listOf("Cooling", "Smothering", "Starving", "Chain breaking"),
                    correctIndex = 1,
                    explanationBn = "স্মাদারিং হলো এমন আগুন নেভানোর পদ্ধতি যা বাতাস ও অক্সিজেনের যোগান বন্ধ করে দহন অবরুদ্ধ করে দেয়।",
                    explanationEn = "Smothering isolates oxygen from the burning fuel, choking the active chemical reaction."
                ),
                QuizQuestion(
                    id = 207,
                    questionBn = "জ্বালানির উচ্চ উৎস বা দাহ্য বস্তু অপসারণের মাধ্যমে আগুন বৃদ্ধির পদ্ধতিকে কী বলে?",
                    questionEn = "What is the fire extinguishing method of removing fuel or cutting fuel lines called?",
                    optionsBn = listOf("শীতলীকরণ", "অক্সিজেন অপসারণ", "অনাহার বা স্টারভিং (Starving)", "রাসায়নিক বাধা"),
                    optionsEn = listOf("Cooling", "Smothering", "Starving", "Chemical inhibition"),
                    correctIndex = 2,
                    explanationBn = "স্টারভিং বা অনাহার প্রক্রিয়ায় আগুনের দাহ্য খাদ্য (জ্বালানি) দূরে সরিয়ে বা গ্যাসের সরবরাহ লক করে আগুন নেভানো হয়।",
                    explanationEn = "Starving cuts off the fire's food source by discarding nearby materials or shutting off valve taps."
                ),
                QuizQuestion(
                    id = 208,
                    questionBn = "পানি ঢেলে দহন বস্তুর তাপমাত্রা তার প্রজ্জ্বলন বিন্দুর নিচে কমিয়ে এনে আগুন নেভানোর বিজ্ঞানসম্মত পদ্ধতি কোনটি?",
                    questionEn = "Which fire extinguishing method reduces the fuel's temperature below its ignition point?",
                    optionsBn = listOf("কুলিং (Cooling)", "স্মাদারিং (Smothering)", "স্টারভিং (Starving)", "চেইন রিঅ্যাকশন ইন্টারাপশন"),
                    optionsEn = listOf("Cooling", "Smothering", "Starving", "Chain interruption"),
                    correctIndex = 0,
                    explanationBn = "কুলিং প্রক্রিয়ায় দাহ্য বস্তুর তাপমাত্রা কমিয়ে ফেলা হয়। এর জন্য পানি সবচেয়ে প্রধান শীতলকারী এজেন্ট।",
                    explanationEn = "Cooling reduces heat levels below the fire threshhold. Liquid water streams are excellent cooling agents."
                ),
                QuizQuestion(
                    id = 209,
                    questionBn = "ভবনে অগ্নিকাণ্ডের সময় কুয়াশার মতো হালকা ছাই বা সাদা ধোঁয়া কিসের উপস্থিতির সংকেত দেয়?",
                    questionEn = "What does light grey or white smoke generally indicate during a building fire?",
                    optionsBn = listOf("ভারী দাহ্য রাসায়নিক দহন", "ভেজা ঘাস, কাঠ, তন্তু বা আর্দ্র বাষ্পের উপস্থিতি", "উচ্চ পরিবাহী প্লাস্টিক পুড়ে যাওয়া", "গ্যাসের বিষাক্ত দহন"),
                    optionsEn = listOf("Heavy toxic chemical burn", "Wet grass, timber, fibers, or high moisture/steam", "Plastics breakdown", "Toxic gas combustion"),
                    correctIndex = 1,
                    explanationBn = "হালকা ধোঁয়া আর্দ্রতা, বাষ্প অথবা ভেজা কাঠ ও সুতির সাধারণ দহনকে নির্দেশ করে, যেখানে অক্সিজেনের পর্যাপ্ততা বিদ্যমান।",
                    explanationEn = "Light smoke indicates complete burning of light, organic timber/textiles mixed with vaporized steam."
                ),
                QuizQuestion(
                    id = 210,
                    questionBn = "অ্যালুমিনাইজড ফাইবার দিয়ে তৈরি ফায়ার প্রক্সিমিটি স্যুট কত ডিগ্রি সেলসিয়াস পর্যন্ত বিকিরণ তাপ সহ্য করতে পারে?",
                    questionEn = "Up to what temperature can an aluminized Fire Proximity Suit withstand radiant heat?",
                    optionsBn = listOf("২০০ ডিগ্রি সেলসিয়াস", "৫০০ ডিগ্রি সেলসিয়াস", "১০০০ ডিগ্রি সেলসিয়াস", "২৫০০ ডিগ্রি সেলসিয়াস"),
                    optionsEn = listOf("200 degrees C", "500 degrees C", "1000 degrees C", "2500 degrees C"),
                    correctIndex = 2,
                    explanationBn = "ফায়ার প্রক্সিমিটি স্যুটের রূপালী প্রলেপ প্রায় ১০০০ ডিগ্রি সেলসিয়াসের বেশি তীব্র বিকিরণ তাপ প্রতিফলিত করে উদ্ধারকারীকে বাঁচায়।",
                    explanationEn = "The reflective outer surface of the proximity suit deflects up to 1000°C of thermal radiation."
                ),
                QuizQuestion(
                    id = 211,
                    questionBn = "ঝুঁকিপূর্ণ রাসায়নিক দুর্ঘটনা, ক্লোরিন বা এসিড গ্যাস লিকেজে উদ্ধার করতে কোন স্যুট ব্যবহার করা বাধ্যতামূলক?",
                    questionEn = "Which suit is mandatory during corrosive acid spills or toxic chlorine gas leakages?",
                    optionsBn = listOf("ফায়ার প্রক্সিমিটি স্যুট", "হ্যাজম্যাট স্যুট (Hazmat / Chemical Suit)", "ডাইভিং ওয়েট স্যুট", "সাধারণ সুতির বয়লার স্যুট"),
                    optionsEn = listOf("Fire proximity suit", "Hazmat Suit / Chemical Suit", "Diving wet suit", "Cotton boiler suit"),
                    correctIndex = 1,
                    explanationBn = "হ্যাজম্যাট বা কেমিক্যাল প্রোটেক্টিভ স্যুট সম্পূর্ণ এয়ার-টাইট বায়ু নিরোধী ও ক্ষয়কারী রাসায়নিকের বিরুদ্ধে দুর্দান্ত কার্যকারী।",
                    explanationEn = "Hazmat suits are sealed polymer units that block acidic burns and prevent inhalation of poisonous vapours."
                ),
                QuizQuestion(
                    id = 212,
                    questionBn = "দাহ্য ধাতু যেমন সোডিয়াম, পটাশিয়াম বা ম্যাগনেসিয়ামে লেগে থাকা আগুন কোন ক্লাসের অন্তর্গত?",
                    questionEn = "Fires involving combustible metals like sodium, potassium, or magnesium belong to which class?",
                    optionsBn = listOf("ক্লাস 'এ'", "ক্লাস 'বি'", "ক্লাস 'সি'", "ক্লাস 'ডি' (Class D)"),
                    optionsEn = listOf("Class A", "Class B", "Class C", "Class D"),
                    correctIndex = 3,
                    explanationBn = "ধাতুর আগুন ক্লাস 'ডি' ভুক্ত, যা নেভাতে বিশেষ ড্রাই মেটাল পাউডার বা শুকনো বালি ব্যবহার করতে হয়। পানি দিলে তীব্র বিস্ফোরণ ঘটে।",
                    explanationEn = "Class D covers volatile metals. Applying water triggers severe hydrogen explosions; dry powder is required."
                ),
                QuizQuestion(
                    id = 213,
                    questionBn = "মোবাইল ফোন, কম্পিউটার সার্ভার বা ল্যাপটপে আগুন লাগলে প্রাথমিক নির্বাপক হিসেবে কোনটি ব্যবহৃত হবে?",
                    questionEn = "What is the best initial extinguisher for computer servers, laptops, or mobile electronics?",
                    optionsBn = listOf("পানি प्रवाह (Water jet)", "ফোম স্প্রে (Foam spray)", "কার্বন ডাই অক্সাইড (CO2)", "ভেজা কম্বল"),
                    optionsEn = listOf("Water jet", "Foam spray", "Carbon Dioxide (CO2)", "Wet blanket"),
                    correctIndex = 2,
                    explanationBn = "সংবেদনশীল ইলেকট্রনিক্সে CO2 গ্যাস ব্যবহার করলে কোনো অবশিষ্টাংশ বা আর্দ্রতা থাকে না, ফলে ক্ষতি ছাড়াই আগুন নিয়ন্ত্রণে আসে।",
                    explanationEn = "CO2 leaves no residue or moisture, preserving delicate circuitry while displacing fire-feeding oxygen."
                ),
                QuizQuestion(
                    id = 214,
                    questionBn = "আবদ্ধ ঘরে বা প্লাস্টিকে লাগা অগ্নিকান্ড থেকে বের হওয়া কুচকুচে কালো ধোঁয়া মূলত কিসের সংকেত দেয়?",
                    questionEn = "What does deep black smoke from an enclosed space or plastic materials indicate?",
                    optionsBn = listOf("অক্সিজেনের সমতা", "আর্দ্র বাষ্পের সঞ্চার", "ভারী হাইড্রোকার্বন ও পিচ দহন এবং ব্যাপক বিষাক্ত কার্বন মনোঅক্সাইডের উৎপত্তি", "সম্পূর্ণ পরিষ্কার দহন"),
                    optionsEn = listOf("Oxygen balance", "Moisture vapor", "Heavy hydrocarbons/plastics combustion and creation of toxic carbon monoxide", "Clean combustion"),
                    correctIndex = 2,
                    explanationBn = "কালো ধোঁয়া বিষাক্ত গ্যাস ও অসম্পূর্ণ দহনের লক্ষণ। এটি চরম ক্ষতিকর কার্বন কণা বহন করে ও দ্রুত শ্বাস বন্ধ করে দেয়।",
                    explanationEn = "Thick black smoke signals toxic combustion of chemical polymers and extremely dangerous carbon monoxide build-up."
                ),
                QuizQuestion(
                    id = 215,
                    questionBn = "তরল দাহ্য জ্বালানির আগুনে পানি ঢাললে কী ভয়াবহ ক্ষতি হতে পারে?",
                    questionEn = "What hazard can happen if water is poured onto a burning liquid fuel like petrol?",
                    optionsBn = listOf("আগুন দ্রুত নিভে যাবে", "জ্বালানি পানির উপর ভেসে উঠে আগুন চারদিকে ছড়িয়ে পড়বে (Boilover)", "জ্বালানি বাষ্পীভূত হবে না", "পানি বিষাক্ত গ্যাসে রূপান্তরিত হবে"),
                    optionsEn = listOf("Fire will extinguish rapidly", "Fuel will float on water and aggressively spread the fire (Boilover)", "Fuel will not evaporate", "Water will turn to toxic gas"),
                    correctIndex = 1,
                    explanationBn = "তেলের ঘনত্ব পানির চেয়ে কম হওয়ায় পেট্রোল পানির ওপরে ভেসে ওঠে এবং জ্বলন্ত তেল চারদিকে বয়ে গিয়ে আগুনকে ভয়াবহভাবে ছড়ায়।",
                    explanationEn = "Petroleum is lighter than water, causing it to float, run off and rapidly spread active fire boundaries."
                )
            )
        ),
        TrainingModule(
            id = 3,
            titleBn = "বিপজ্জনক পরিস্থিতি ও উদ্ধার কার্যক্রম",
            titleEn = "Disaster & Rescue Operations",
            icon = "shield",
            descriptionBn = "ভূমিকম্প, বিল্ডিং ধস, রাসায়নিক দুর্ঘটনা এবং প্রতিকূল পরিবেশ থেকে জানমাল উদ্ধারের আধুনিক রণকৌশলসমূহ।",
            descriptionEn = "Tactics for structural collapse rescue, hazardous chemical spills, adverse site control, and diver signals.",
            chapters = listOf(
                Chapter(
                    titleBn = "বিপজ্জনক রাসায়নিক পদার্থ ও চেনার উপায়",
                    titleEn = "Hazardous Chemicals & Identification",
                    contentBn = "বিপজ্জনক রাসায়নিক ট্যাংক ও কনটেইনার সনাক্ত করতে আন্তর্জাতিক 'UN Number' এবং বিশ্ববিখ্যাত 'NFPA 704' ডায়মন্ড কোড ব্যবহার করা হয়।\n\nNFPA কোডের ৪টি কালার সেগমেন্ট:\n• নীল (Blue): স্বাস্থ্য ঝুঁকি (Health Hazard)\n• লাল (Red): জ্বলনশীলতা (Flammability)\n• হলুদ (Yellow): রাসায়নিক সক্রিয়তা (Reactivity)\n• সাদা (White): বিশেষ সতর্কতা (যেমন: পানির সাথে বিক্রিয়াশীলতা)।",
                    contentEn = "Chemical threats are cataloged via UN Codes and the NFPA 704 Diamond emblem:\n\n• Blue Quadrant: Health hazard severity.\n• Red Quadrant: Fire flammability tendency.\n• Yellow Quadrant: Chemical instability/reactivity level.\n• White Quadrant: Special precautions (e.g. Acid, Alkaline, Water-reactive)."
                ),
                Chapter(
                    titleBn = "দুর্ঘটনায় সাড়া প্রদানের ধারাবাহিক কার্যক্রম",
                    titleEn = "Standard Emergency Response Flow",
                    contentBn = "যেকোনো বড় দুর্ঘটনায় উদ্ধার ডিলের জন্য ৫টি সুনির্দিষ্ট ধাপ অনুসরণ করা আবশ্যক:\n\n১. সাইজ-আপ (Size-up): ঘটনাস্থলের ঝুকিঁ ও সার্বিক তথ্য মূল্যায়ন করা\n২. আইসোলেশন (Isolation): এলাকা সুরক্ষিত ও অবরুদ্ধ করা\n৩. সার্চ বা তল্লাশি (Search): শাব্দিক বা চাক্ষুষ মাধ্যমে আটকে পড়াদের অবস্থান নির্ণয়\n৪. রেসকিউ বা উদ্ধার (Rescue): নিরাপদ নিষ্কাশন ও প্রথম চিকিৎসা\n৫. টার্মিনেশন (Termination): পুনরায় গোছানো ও প্রতিবেদন পেশ করা।",
                    contentEn = "Incident stabilization matches 5 systematic phases:\n\n1. Size-up: Observing and evaluating initial situational risks.\n2. Isolation: Establishing safe cordons to prohibit crowds.\n3. Search: Mapping victim locations via verbal callouts/thermal imaging.\n4. Rescue: Safe extraction, triage and initial life-support.\n5. Termination: Inventory check-out, cleanup, and de-brief."
                ),
                Chapter(
                    titleBn = "অগ্নি নির্বাপণে প্রতিকূল পরিস্থিতি",
                    titleEn = "Adverse Conditions in Firefighting",
                    contentBn = "অগ্নিকাণ্ডে সাড়াদানের সময় সবচেয়ে মারাত্মক দুটি বিরূপ পরিস্থিতি হলো:\n\n• ফ্ল্যাশওভার (Flashover): আকস্মিক ও তীব্র উত্তাপের কারণে একটি আবদ্ধ ঘরের সকল দাহ্য পদার্থে একযোগে সম্পূর্ণভাবে আগুন লেগে যাওয়া।\n• ব্যাকড্রাফট (Backdraft): একটি বন্ধ ঘরে অক্সিজেনের অভাবে আগুন ঝিমিয়ে পড়ে। যখন হুট করে দরজা বা জানালা খোলার মাধ্যমে অক্সিজেন প্রবেশ করে, তখন ক্ষিপ্র গতিতে একটি বিধ্বংসী বিস্ফোরণ সৃষ্টি হয়। এটি রোধে খোলার আগে ছাদ বা উপরিভাগ ভেন্টিলেশন করা আবশ্যক।",
                    contentEn = "Firefighters face extremely precarious thermal phenomena:\n\n• Flashover: Simultaneous radiant heat ignition of every combustible object in an enclosed space.\n• Backdraft: Explosive fire escalation occurring when fresh oxygen enters an oxygen-starved enclosed space. Prevented by dynamic vertical rooftop ventilation."
                ),
                Chapter(
                    titleBn = "টুলস, ইকুইপমেন্ট ও এক্সেসরিজ",
                    titleEn = "Tools, Equipment & Accessories",
                    contentBn = "উদ্ধার অভিযানে ব্যবহৃত আধুনিক লাইফ সাশ্রয়ী টুলসসমূহ:\n\n• হাইড্রোলিক স্প্রেডার ও কাটার (Hydraulic Cutter/Spreader): দুর্ঘটনাক্রান্ত গাড়ি বা লোহা কেটে দ্রুত মানুষ বের করার যন্ত্র।\n• এয়ার লিফটিং ব্যাগ (Air Lifting Bag): ধসে পড়া ভারী কংক্রিট বা স্ল্যাব ফুলিয়ে তোলার বিশেষ ব্যাগ।\n• চেইন করাত (Chainsaw): ভারী গাছ বা কাঠ কাটার দ্রুততম জ্বালানি চালিত করাত।",
                    contentEn = "Contemporary lifesaving extraction tools include:\n\n• Hydraulic Cutter & Spreader: Shears high-grade automotive steel and expands collapsed frames.\n• Pneumatic Air Lifting Bags: Inflatable heavy-duty synthetic bags lifting concrete structures.\n• Petrol Chainsaws: Gasoline-driven cutters used to carve timber and structural rubble."
                ),
                Chapter(
                    titleBn = "নজল হ্যান্ডলিং টেকনিক",
                    titleEn = "Nozzle Handling Techniques",
                    contentBn = "পাইপ থেকে পানি দেওয়ার গতি ও ধরন নজলের ড্রিল দ্বারা নিয়ন্ত্রিত হয়:\n\n১. সলিড/স্ট্রেট স্ট্রিম (Solid Stream): দূর থেকে সরাসরি আগুনের মূলে পানি দিয়ে গভীর দহন নেভানো।\n২. ফগ বা স্প্রে প্যাটার্ন (Fog Pattern): কুয়াশার মতো পানির চাদর তৈরি করা, যা বিষাক্ত ধোঁয়া ধুয়ে ফেলার পাশাপাশি উত্তাপ হ্রাস করে উদ্ধারকারীদের নিজেদের সুরক্ষাকবচ হিসেবে কাজ করে।",
                    contentEn = "Master fire stream control techniques using advanced nozzle positions:\n\n1. Solid/Straight Stream: Direct water jet delivering high force to penetrate the seat of deep-seated fires.\n2. Fog/Vapor Spray: Fine water mist design utilized for scrubbing carbon gases, rapid cooling, and providing a protective shield for firefighting teams."
                ),
                Chapter(
                    titleBn = "ডাইভিং অ্যাপারেটাস ও সংকেত",
                    titleEn = "Diving Apparatus & Signals",
                    contentBn = "পানির তলে উদ্ধার অভিযানে ডুবুরিরা SCUBA (Self-Contained Underwater Breathing Apparatus) সেট এবং বিশেষ ডাইভিং স্যুট পরিধান করেন। দৃশ্যমানতা কম থাকায় 'লাইফ লাইন' দড়ির টানের সাহায্যে যোগাযোগ করা হয়:\n\n• ১ বার আলতো টান: 'আমি ঠিক আছি' (All OK)\n• ২ বার টান: 'উপরে তোলার গতি বাড়াও' (Speed up / Pull me up)\n• ৩ বা ততোধিক বার ঘনঘন টান: 'আমি বিপদে পড়েছি, দ্রুত উদ্ধার করো' (Emergency Distress).",
                    contentEn = "Underwater search and rescue necessitates deep SCUBA gears and reliable visual/rope line communications:\n\n• 1 Tug: 'I am doing well' (All OK).\n• 2 Tugs: 'Advance / Pull me up'.\n• 3+ Rapid Tugs: 'Critical hazard / Save me immediately'."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 301,
                    questionBn = "উদ্ধার অভিযানের সময় ফায়ার ফাইটারের জন্য প্রধান অগ্রাধিকার কোনটি?",
                    questionEn = "What is the top priority for a firefighter during a rescue operation?",
                    optionsBn = listOf("নিজের নিরাপত্তা", "আক্রান্ত ব্যক্তির উদ্ধার", "মিডিয়ার সামনে ব্রিফিং", "মালামাল রক্ষা"),
                    optionsEn = listOf("Self-safety", "Victim rescue", "Media briefing", "Saving property"),
                    correctIndex = 0,
                    explanationBn = "ফায়ার সার্ভিসের নীতি অনুযায়ী উদ্ধারকারীর নিজের নিরাপত্তা সর্বাগ্রে। আপনি নিরাপদ না থাকলে কাউকে বাঁচাতে পারবেন না।",
                    explanationEn = "According to operating principles, personal safety is the top priority. A rescuer must stay safe to perform a rescue."
                ),
                QuizQuestion(
                    id = 302,
                    questionBn = "NFPA 704 ডায়মন্ড কোডে নীল (Blue) রঙটি কিসের তীব্রতা বা মাত্রা মূল্যায়ন করে?",
                    questionEn = "What does the Blue quadrant in the NFPA 704 Diamond evaluate?",
                    optionsBn = listOf("জ্বলনশীলতা (Flammability)", "স্বাস্থ্য ঝুঁকি (Health Hazard)", "রাসায়নিক সক্রিয়তা (Reactivity)", "বিশেষ সতর্কতা (Special Alert)"),
                    optionsEn = listOf("Flammability", "Health Hazard", "Reactivity", "Special Hazard"),
                    correctIndex = 1,
                    explanationBn = "NFPA ডায়মন্ডের নীল রঙ স্বাস্থ্যের ওপর ক্ষতিকর প্রভাব ও ঝুঁকির মাত্রা নির্দেশ করে (০ ফরে নিষ্ক্রিয় এবং ৪ অত্যন্ত মারাত্মক)।",
                    explanationEn = "Blue signifies toxicity and health ratings, ranging from 0 (insignificant) to 4 (deadly warning)."
                ),
                QuizQuestion(
                    id = 303,
                    questionBn = "NFPA 704 ডায়মন্ডের লাল (Red) রঙের অংশটি মূলত কী তথ্য বহন করে?",
                    questionEn = "What information does the Red quadrant of the NFPA 704 Diamond carry?",
                    optionsBn = listOf("পানির সাথে বিক্রিয়া", "জ্বলনশীলতা বা ফ্ল্যামেবিলিটি রেটিং (Flammability)", "তেজস্ক্রিয়তা ঝুঁকি", "অ্যাসিডের ক্ষয়কারিতা"),
                    optionsEn = listOf("Water reactivity", "Flammability rating", "Radiation risk", "Acid corrosivity"),
                    correctIndex = 1,
                    explanationBn = "লাল অংশ আগুনের প্রজ্জ্বলন ক্ষমতার রেটিং দেয়, যা তাপ বৃদ্ধির সাথে দাহ্যতা নির্দেশ করে。",
                    explanationEn = "Red identifies fire flammability risk levels and details burning ignition flash points."
                ),
                QuizQuestion(
                    id = 304,
                    questionBn = "বদ্ধ অগ্নিকাণ্ড কক্ষে বাতাসের ঘাটতির পর পুনরায় হঠাৎ অক্সিজেন প্রবেশ করালে যে বিধ্বংসী বিস্ফোরণ ঘটে তাকে কী বলে?",
                    questionEn = "What is the explosive fire phenomenon caused by introducing oxygen into an oxygen-starved room called?",
                    optionsBn = listOf("ফ্ল্যাশওভার (Flashover)", "ব্যাকড্রাফট (Backdraft)", "চিমনি ইফেক্ট (Chimney Effect)", "ফ্ল্যাশ বার্ন (Flash burn)"),
                    optionsEn = listOf("Flashover", "Backdraft", "Chimney Effect", "Flash burn"),
                    correctIndex = 1,
                    explanationBn = "অক্সিজেন-ক্ষুধার্ত বদ্ধ কামরায় হুট করে দরজা-জানালা খুললে অক্সিজেন ঝোড়ো বেগে প্রবেশ করে বিধ্বংসী 'ব্যাকড্রাফট' বিস্ফোরণ ঘটায়।",
                    explanationEn = "Backdraft is a thermal explosion triggered when fresh ventilation fuels a sealed, superheated, oxygen-starved room."
                ),
                QuizQuestion(
                    id = 305,
                    questionBn = "ভয়াবহ ব্যাকড্রাফট বিস্ফোরণ প্রতিরোধে ভবন খোলার পূর্বে প্রধান উদ্ধার কৌশল কোনটি?",
                    questionEn = "What is the primary firefighting control method to prevent a dangerous Backdraft?",
                    optionsBn = listOf("নিরাপদ ছাদ বা ভবনের উঁচুতে সুপরিকল্পিত ভেন্টিলেশন করা (Vertical Ventilation)", "ভবনের গোড়ায় উচ্চচাপে পানি স্প্রে করা", "ভেতরে কার্বন ডাই অক্সাইড গ্যাস সিলিন্ডার ছুঁড়ে মারা", "জানালাগুলো একযোগে ভেঙে ফেলা"),
                    optionsEn = listOf("Vertical Ventilation (Opening roof or top areas first)", "Spraying high-pressure water at base points", "Throwing CO2 gas cylinders inside", "Breaking all lower windows together"),
                    correctIndex = 0,
                    explanationBn = "ভবনের উপরে ছাদ বা ভেন্ট খুলে দিয়ে গ্যাসের তাপ ও অসম্পূর্ণ কুয়াশা বের করে দেওয়া ব্যাকড্রাফট প্রতিরোধের সেরা উপায়।",
                    explanationEn = "Creating dynamic rooftop openings lets superheated fuel escape vertically, eliminating high backdraft potential."
                ),
                QuizQuestion(
                    id = 306,
                    questionBn = "একটি আবদ্ধ ঘরের মেঝে থেকে ছাদ পর্যন্ত সমস্ত দাহ্য পদার্থ একযোগে সম্পূর্ণ দহন লাভ করার অবস্থাকে কী বলে?",
                    questionEn = "What is the sudden phase where all exposed combustible objects in an enclosed room ignite simultaneously called?",
                    optionsBn = listOf("ব্যাকড্রাফট (Backdraft)", "ফ্ল্যাশওভার (Flashover)", "স্মাদারিং (Smothering)", "ড্রাই ফায়ার রেট"),
                    optionsEn = listOf("Backdraft", "Flashover", "Smothering", "Dry fire rate"),
                    correctIndex = 1,
                    explanationBn = "ফ্ল্যাশওভার হলো আগুনের অবাধ তাপ বিকিরণের চূড়ান্ত পর্যায় যখন ঘরের সব বস্তু একযোগে দহনে স্বতঃস্ফূর্তভাবে অংশ নেয়।",
                    explanationEn = "Flashover highlights the intense radiant heat phase where every nearby surface reaches ignition point at once."
                ),
                QuizQuestion(
                    id = 307,
                    questionBn = "উদ্ধার অভিযানে দুর্ঘটনাক্রান্ত লোহা বা শক্ত কপাটক কেটে দ্রুত ফাঁদবন্দী ভিকটিমকে উদ্ধারে চমৎকার হাইড্রোলিক সঞ্জাম কোনটি?",
                    questionEn = "Which hydraulic equipment is primarily used to shear metals and spread collapsed structures for victim extraction?",
                    optionsBn = listOf("হাইড্রোলিক কাটার ও স্প্রেডার (Hydraulic Cutter/Spreader)", "হাইড্রোলিক জ্যাক পাম্প", "স্লিক রড লিফটার", "চেন ক্রেন"),
                    optionsEn = listOf("Hydraulic Cutter and Spreader", "Hydraulic Jack Pump", "Slick rod lifter", "Chain Crane"),
                    correctIndex = 0,
                    explanationBn = "হাইড্রোলিক স্প্রেডার চাপ দিয়ে গাড়ির লোহা ফাঁক করতে পারে এবং কাটার দিয়ে লোহা অত্যন্ত সহজে কেটে উদ্ধার করা যায়।",
                    explanationEn = "Hydraulic cutters and spreaders apply immense pressure to sever steel braces and widen entry paths."
                ),
                QuizQuestion(
                    id = 308,
                    questionBn = "ভেঙে পড়া ভারী স্ল্যাব বা কংক্রিটের কংক্রিট পিলার ফুলিয়ে তুলে ফাঁকা স্থান বের করে মানুষ বাঁচাতে ব্যবহৃত প্রযুক্তি কোনটি?",
                    questionEn = "Which pneumatic technology is deployed to raise collapsed heavy concrete slabs or structural beams?",
                    optionsBn = listOf("এয়ার লিফটিং ব্যাগ (Pneumatic Air Lifting Bag)", "বৈদ্যুতিক হ্যান্ডহেল্ড ক্রেন", "লোহার ক্রেন পুল", "চামচ জ্যাক"),
                    optionsEn = listOf("Pneumatic Air Lifting Bags", "Electric handheld cranes", "Iron crane pulls", "Spoon jacks"),
                    correctIndex = 0,
                    explanationBn = "এয়ার লিফটিং ব্যাগ বাতাস ঢুকিয়ে ফুলিয়ে তোলা হয় যা ৪০-৫০ টন ওজনের স্ল্যাবকেও সহজে উপরে তুলতে অনন্য কার্যকারী।",
                    explanationEn = "High-pressure inflatable pneumatic bags expand vertically, allowing swift rescue pathways under debris."
                ),
                QuizQuestion(
                    id = 309,
                    questionBn = "ডুবুরিদের সাথে লাইফ লাইন বা দড়ির যোগাযোগের কোড অনুযায়ী ডুবুরি '১ বার আলতো টান' দিলে তার অর্থ কী?",
                    questionEn = "In SCUBA line communication signals, what does a single pull (1 Tug) signify?",
                    optionsBn = listOf("আমি চরম বিপদে পড়েছি", "উপরে তোলার গতি বাড়িয়ে দাও", "আমি পানির তলে একদম ঠিক আছি (All OK)", "দড়ি আলগা করো"),
                    optionsEn = listOf("I am in deep danger", "Speed up my evacuation", "I am doing well under water (All OK)", "Slack the rope"),
                    correctIndex = 2,
                    explanationBn = "১ বার টানের অর্থ হলো ডুবুরির সার্বিক অবস্থা ঠিক রয়েছে এবং পানির তলে উদ্ধার কার্যক্রম স্বাভাবিক চলছে।",
                    explanationEn = "One simple tug means 'All OK', showing the diver is intact and operating normally."
                ),
                QuizQuestion(
                    id = 310,
                    questionBn = "পানির তলে কোনো ডুবুরি দড়িতে ক্রমাগত '৩ বা ততোধিক বার ঘনঘন টান' দিলে সিগন্যালে তা কী নির্দেশ করে?",
                    questionEn = "In SCUBA signaling, what do three or more rapid line tugs represent?",
                    optionsBn = listOf("আমি ঠিক আছি", "পানির নিচে সুন্দর গতিতে উদ্ধার করছি", "আমি বিপদে পড়েছি, দ্রুত টেনে উপরে তোলো (Emergency Distress)", "দড়িটি ওপরে তুলে নাও"),
                    optionsEn = listOf("All OK", "Proceeding smoothly downward", "I am in critical distress, pull me up immediately", "Retrieve the rope"),
                    correctIndex = 2,
                    explanationBn = "৩ বা ততোধিক বার ঘনঘন জোরদার টানের অর্থ হলো ডুবুরি অক্সিজেন শেষ হওয়া বা লোহায় আটকে চরম বিপদে পড়েছে ও উদ্ধার চায়।",
                    explanationEn = "Three or more repeated frantic tugs demand an immediate emergency extraction due to underwater life threats."
                ),
                QuizQuestion(
                    id = 311,
                    questionBn = "কুয়াশার মতো সূক্ষ্ম পানির চাদর তৈরি করে বিষাক্ত ধোঁয়া ধোয়ার সাথে উদ্ধারকারীদের ঢাল হিসেবে কাজ করে কোন নজল প্যাটার্ন?",
                    questionEn = "Which water stream pattern scrubs toxic smoke from air and provides a thermal heat shield for the crew?",
                    optionsBn = listOf("সলিড/স্ট্রেট স্ট্রিম (Solid Stream)", "ফগ বা স্প্রে প্যাটার্ন (Fog Pattern)", "কুপলিং রান", "সোজা ধারাল জেট"),
                    optionsEn = listOf("Solid Stream", "Fog Pattern", "Coupling Run", "Sharp straight jet"),
                    correctIndex = 1,
                    explanationBn = "ফগ বা বাষ্প প্যাটার্ন কুয়াশার মতো বৃত্ত ছড়িয়ে বাষ্পের তাপ দ্রুত শুষে নেয় এবং উদ্ধারকারী দলের সুরক্ষাকবচ হিসেবে কাজ করে।",
                    explanationEn = "The fine water droplets of a fog pattern absorb heat rapidly and clean toxic soot from localized atmospheres."
                ),
                QuizQuestion(
                    id = 312,
                    questionBn = "৫টি ধাপের রেসপন্স ফ্লো-তে ঘটনাস্থলের ঝুঁকি ও বিপদ তথ্য তাৎক্ষণিক মূল্যায়ন করার প্রথম ধাপকে কী বলা হয়?",
                    questionEn = "What is the initial phase of analyzing scene safety and incident data on the spot called?",
                    optionsBn = listOf("আইসোলেশন (Isolation)", "সাইজ-আপ (Size-up)", "সার্চ বা খোজা", "উদ্ধার বা রেসকিউ"),
                    optionsEn = listOf("Isolation", "Size-up", "Search", "Rescue"),
                    correctIndex = 1,
                    explanationBn = "সাইজ-আপ হলো চোখের নিমিষে ঘটনাস্থলের চতুর্দিক, বায়ুর গতি, আগুনের তীব্রতা ও সম্ভাব্য ঝুঁকি বিচার করার প্রাথমিক ধাপ।",
                    explanationEn = "Size-up is the immediate assessment of situational risks, access corridors, and safety factors before deployment."
                ),
                QuizQuestion(
                    id = 313,
                    questionBn = "৫টি ধাপের রেসপন্স চেইনে সরঞ্জামাদি বুঝিয়ে নেওয়া, হিসাব পরীক্ষা ও স্টেশনে ফিরে আসার শেষ ধাপের নাম কী?",
                    questionEn = "What is the final phase of checking tools, returning to quarters, and writing reports called?",
                    optionsBn = listOf("উদ্ধার সমাপ্তি বা টার্মিনেশন (Termination)", "আইসোলেশন", "সার্চ কার্যক্রম", "সাইজ-আপ তথ্য"),
                    optionsEn = listOf("Termination", "Isolation", "Search operation", "Size-up"),
                    correctIndex = 0,
                    explanationBn = "টার্মিনেশন হলো উদ্ধারকাজ শেষের পর সরঞ্জামের হিসাব বুঝে নিয়ে কন্ট্রোল রুমে কাজের সমাপ্তি প্রতিবেদন পাঠানোর প্রক্রিয়া।",
                    explanationEn = "Termination ends the dispatch callout with full gear checks, debriefs, and system logging."
                ),
                QuizQuestion(
                    id = 314,
                    questionBn = "পানির নিচে শ্বাস নেওয়ার স্বয়ংসম্পূর্ণ অ্যাপারেটাস সেট SCUBA এর পূর্ণরূপ কী?",
                    questionEn = "What does the abbreviation SCUBA stand for in underwater diving gear operations?",
                    optionsBn = listOf("Safe Control Under Blue Abyss", "Self-Contained Underwater Breathing Apparatus", "Sub-Surface Cable Under Breathing Air", "Sea Control Unit Breathing Active"),
                    optionsEn = listOf("Safe Control Under Blue Abyss", "Self-Contained Underwater Breathing Apparatus", "Sub-Surface Cable Under Breathing Air", "Sea Control Unit Breathing Active"),
                    correctIndex = 1,
                    explanationBn = "SCUBA এর পূর্ণরূপ হলো 'Self-Contained Underwater Breathing Apparatus' যা স্বাধীনভাবে পানির নিচে ডুবুরিকে বাতাস প্রদান করে।",
                    explanationEn = "SCUBA means Self-Contained Underwater Breathing Apparatus, carrying compressed high-purity breathing air."
                ),
                QuizQuestion(
                    id = 315,
                    questionBn = "NFPA ডায়মন্ডের হলুদ (Yellow) রঙ দ্বারা পদার্থের কোন চরম ক্ষতিকর বৈশিষ্ট চিহ্নিত করা হয়?",
                    questionEn = "What physical property does the Yellow quadrant in the NFPA 704 Diamond represent?",
                    optionsBn = listOf("অগ্ন্যুৎপাত ক্ষমতা", "তেজস্ক্রিয় বিকিরণ", "রাসায়নিক স্থায়িত্বহীনতা বা সক্রিয়তা (Reactivity / Instability)", "বিশেষ বিষাক্ত গ্যাস"),
                    optionsEn = listOf("Flammability trigger", "Nuclear radiation", "Chemical instability/reactivity", "Special poisonous gas"),
                    correctIndex = 2,
                    explanationBn = "হলুদ অংশ পদার্থের অস্থিরতা বা বিস্ফোরণহীন রাসায়নিক তীব্রতা প্রকাশ করে। ৪ রেটিং থাকলে তা সামান্য তাপে বিস্ফোরক হয়।",
                    explanationEn = "Yellow signifies reactivity, evaluating how violently a chemical substance reacts when mixed with heat/pressure."
                )
            )
        ),
        TrainingModule(
            id = 4,
            titleBn = "অগ্নি নির্বাপণ কৌশল ও মাঠ প্রশিক্ষণ",
            titleEn = "Firefighting Tactics & Field Training",
            icon = "sports_score",
            descriptionBn = "হোজ ড্রিল, স্মোক অ্যান্ড ভেন্টিলেশন ম্যানেজমেন্ট, ব্যবহৃত গিয়ার এবং মাঠ পর্যায়ের ঝুঁকিপূর্ণ দায়িত্বের বিবরণী।",
            descriptionEn = "Hose running drills, smoke/ventilation controls, structural gears, and hazardous service guidelines.",
            chapters = listOf(
                Chapter(
                    titleBn = "হোজ গুটানোর পদ্ধতি ও হোজ ধরার নিয়মাবলী",
                    titleEn = "Hose Rolling Codes & Handling Rules",
                    contentBn = "ফায়ার হোজ পাইপ পরিচালনা মাঠ ড্রিলে সবচেয়ে গুরুত্বপূর্ণ। হোজ গুটিয়ে রাখার প্রধান দুটি নিয়ম:\n\n১. ফ্ল্যাট রোল (Flat Roll): সাধারণ ও একক বৃত্তাকার রোল।\n২. ডাচ রোল (Dutch Roll): দ্রুত খোলার সুবিধার্থে কুপলিং দুটিকে মাঝখানে রেখে একসাথে ডাবল ভাঁজে রোল করা।\n\nহোজ ধরার মূল নিয়ম: নোজেলে পানির উচ্চচাপের কারণে ব্যাকপ্রেশার তৈরি হয়। তাই হোজকে সবসময় সোজা দাঁড়িয়ে, সামনের পা শক্ত করে মাটির সাথে সেঁটে এবং কনুই ও উরুর ভারসাম্য কাজে লাগিয়ে দৃঢ়ভাবে ধরতে হবে।",
                    contentEn = "Precision hose handling is essential for structural firefighting teams. Roll types include:\n\n1. Flat Roll: Circular rolling outwards from male coupling.\n2. Dutch Roll: Rolled from fold with both couplings accessible in the center for high-speed layout.\n\nHandling Rule: Always stand firm in an athletic stance using front leg ballast to absorb structural backup hose reactions."
                ),
                Chapter(
                    titleBn = "স্মোক ম্যানেজমেন্ট/ভেন্টিলেশন কলাকৌশল",
                    titleEn = "Smoke Management and Ventilation",
                    contentBn = "ভেন্টিলেশন হলো অগ্নিকাণ্ড কবলিত ভবন থেকে উত্তপ্ত বায়ু, বিষাক্ত গ্যাস ও ধোঁয়া নিয়ন্ত্রিত উপায়ে বের করে দেওয়ার কৌশল।\n\nপ্রধানত দুই প্রকার ভেন্টিলেশন ডিল করা হয়:\n• প্রাকৃতিক ভেন্টিলেশন (Natural Ventilation): খোলা জানালা বা ছাদের ভেন্ট ব্যবহার করে ধোঁয়া দূর করা।\n• যান্ত্রিক ভেন্টিলেশন (Mechanical Ventilation): পজিটিভ প্রেশার ফ্যান (PPV) বা নেগেটিভ প্রেশার এক্সহস্ট ব্যবহার করে ধোঁয়া বাইরে বের করা। এটি উদ্ধারকারীদের দৃশ্যমানতা বৃদ্ধি করে এবং দম বন্ধ হওয়া আটকায়।",
                    contentEn = "Ventilation is the systematic clearance of intense toxic smoke, thermal energy, and hazardous gases from fires:\n\n• Natural Ventilation: Utilizing physical structural openings like windows and roof hatches.\n• Mechanical Ventilation: Deploying external high-velocity fans (Positive Pressure Ventilation - PPV or Negative Exhaust) to pull smoke out, boosting interior visibility."
                ),
                Chapter(
                    titleBn = "অগ্নি নির্বাপণ ও উদ্ধার কাজে ব্যবহৃত গিয়ার",
                    titleEn = "Fire and Rescue Gears",
                    contentBn = "মাঠ ড্রিলে ও সক্রিয় অগ্নি নির্বাপণে প্রতিটি কর্মীর জন্য ৫টি গিয়ার পরিধান করা আবশ্যক:\n\n১. ফায়ার হেলমেট (Helmet): মাথা ও চোখের সুরক্ষায় হিট রেজিসট্যান্ট হেলমেট।\n২. ফায়ার কোট ও ট্রাউজার (Fire Turnout): ৩টি স্বয়ংসম্পূর্ণ থার্মাল লেয়ারে তৈরি পোশাক।\n৩. SCBA সেট (Breathing Apparatus): বিষাক্ত ধোঁয়ায় শ্বাস নিতে অক্সিজেন সিলিন্ডার সমৃদ্ধ সেট।\n৪. থার্মাল বুট (Boots) এবং ৫. ভারী ফায়ার গ্লাভস (Gloves)।",
                    contentEn = "Active firefighting demands five certified personal gears:\n\n1. Structural Fire Helmet: Severe thermal impact protection.\n2. Fire Turnout Coat & Pants: Multi-layered heat-retardant synthetic fibers.\n3. SCBA Respirator: Standard self-contained air cylinders supporting oxygenation.\n4. Heat Rated Boots, and 5. Specialized heavy-duty tactical fire-retardant gloves."
                ),
                Chapter(
                    titleBn = "পদক ও সম্মাননা",
                    titleEn = "Medals & Commendations",
                    contentBn = "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্সে সাহসিকতাপূর্ন ও গৌরবময় অবদানের জন্য ৫টি সম্মানজনক রাষ্ট্রীয় পদক প্রদান করা হয়:\n\n১. সরকারি সাহসিকতা পদক (Gallantry Medal)\n২. রাষ্ট্রপতির ফায়ার সার্ভিস পদক (President's Fire Service Medal)\n৩. বিশেষ সেবা পদক (Special Service Medal)\n৪. মহাপরিচালক এক্সেলেন্সি মেডেল এবং ৫. দীর্ঘকালীন কৃতিত্বপূর্ণ মেডেল।",
                    contentEn = "Significant acts of bravery during national rescue operations are honored with five major awards:\n\n1. State Gallantry Medals.\n2. President's Fire Service Medal for Valor.\n3. Special Service Commendations.\n4. Director General's Medal of Excellence.\n5. Long-Service Achievement Awards."
                ),
                Chapter(
                    titleBn = "কতিপয় পরিভাষা",
                    titleEn = "Terminology Definitions",
                    contentBn = "মাঠ অনুশীলনে ব্যবহৃত সাধারণ ও কোড পরিভাষাসমূহ:\n\n• 'ব্রেক-ইন' (Break-In): পাইপলাইনে পানির প্রবাহ চালু করার তাত্ক্ষণিক সংকেত।\n• 'স্ট্যান্ড-বাই' (Standby): সতর্ক ও প্রস্তুত অবস্থানে থাকা।\n• 'আউট অফ সার্ভিস' (Out of Service): কোনো সরঞ্জাম বা ইঞ্জিন বিকল বা ত্রুটিযুক্ত থাকা।\n• 'মে ডে' (Mayday): অগ্নিকাণ্ডের মাঝে কর্মী নিজে আটকা পড়লে জীবন রক্ষার্থে বৈশ্বিক সাহায্য সংকেত।",
                    contentEn = "Ground communication vocabulary contains essential operational cues:\n\n• Break-In: Order to charge water lines immediately.\n• Standby: Remain in highly alert situational preparedness.\n• Out of Service: Indication of temporary equipment failure or defect.\n• Mayday: Global radio voice distress calling for urgent rescue of a trapped firefighter."
                ),
                Chapter(
                    titleBn = "মাসিক ঝুকিঁ ভাতা ও শ্রেণি বিন্যাস",
                    titleEn = "Monthly Hazard Allowance and Grades",
                    contentBn = "ঝুঁকিপূর্ণ দায়িত্ব সঠিকভাবে প্রতিপালনের জন্য সরকারের পক্ষ থেকে কর্মীদের মাসিক ঝুঁকি ভাতা প্রদান করা হয়। এটি তাদের কাজের ক্ষেত্র, স্টেশনের ধরন (এ, বি বা সি গ্রেড) এবং চাকরির সক্রিয় মেয়াদের সমন্বয় অনুযায়ী সরকারের গেজেট অনুসারে প্রদান করা হয়ে থাকে।",
                    contentEn = "To acknowledge risk factor engagement on active calls, personnel receive customized monthly hazard allowances scaled to rank classifications, duty shifts, and station grades (Class A, B, and C)."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 401,
                    questionBn = "মই (Ladder) দেওয়ালের সাথে কত ডিগ্রি কোণে স্থাপন করা সবচেয়ে নিরাপদ?",
                    questionEn = "At what angle should a ladder be set against a wall for maximum safety?",
                    optionsBn = listOf("৪৫ ডিগ্রি", "৬০ ডিগ্রি", "৭৫ ডিগ্রি", "৯০ ডিগ্রি"),
                    optionsEn = listOf("45 degrees", "60 degrees", "75 degrees", "90 degrees"),
                    correctIndex = 2,
                    explanationBn = "দেয়ালের সাথে ৭৫ ডিগ্রি কোণে মই স্থাপন শারীরিক ভারসাম্য ও নিরাপদ আরোহণের জন্য আন্তর্জাতিকভাবে স্বীকৃত।",
                    explanationEn = "A 75-degree climbing angle provides optimum structural stability and ergonomic safety."
                ),
                QuizQuestion(
                    id = 402,
                    questionBn = "সহজে বহনযোগ্য এবং দ্রুত খোলার জন্য কুপলিং দুটিকে মাঝখানে রেখে চমৎকার ভাঁজ করে হোজ গুটানো পদ্ধতিকে কী বলে?",
                    questionEn = "Which hose rolling method rolls double-layered with both couplings accessible in the center?",
                    optionsBn = listOf("ফ্ল্যাট রোল (Flat Roll)", "ডাচ রোল (Dutch Roll)", "ডাবল স্প্লিট রোল", "হ্যান্ড রট"),
                    optionsEn = listOf("Flat Roll", "Dutch Roll", "Double Split Roll", "Hand Roll"),
                    correctIndex = 1,
                    explanationBn = "ডাচ রোলে হোজ পাইপ মাঝখান থেকে ডাবল ভাঁজ করে গোটানো হয়। ফলে টান মাত্রই একসাথে দ্বিগুণ গতিতে পুরো পাইপ খুলে যায়।",
                    explanationEn = "The Dutch Roll folds the hose in half first, allowing both connections to be grabbed and laid out rapidly."
                ),
                QuizQuestion(
                    id = 403,
                    questionBn = "অগ্নিকাণ্ডে বা বিষাক্ত বেড়াজালে আটকে পড়ে ফায়ার ফাইটার নিজে জীবন ঝুঁকিতে পড়লে সাহায্য চাওয়ার অফিশিয়াল সিগন্যাল কী?",
                    questionEn = "What is the official radio distress signal transmitted when a firefighter's life is in imminent danger?",
                    optionsBn = listOf("এসওএস (SOS)", "মে ডে (Mayday)", "কোড রেড (Code Red)", "হেল্প কল"),
                    optionsEn = listOf("SOS", "Mayday", "Code Red", "Help Call"),
                    correctIndex = 1,
                    explanationBn = "রেডিও মারফত 'মে ডে' (Mayday) সংকেত প্রেরণ করা মাত্রই স্টেশনের সমস্ত কার্যক্রম বন্ধ করে ঐ কর্মী উদ্ধারের দল পাঠানো হয়।",
                    explanationEn = "Mayday is the priority radio distress call announcing a downed or trapped firefighter needing immediate rescue."
                ),
                QuizQuestion(
                    id = 404,
                    questionBn = "মাঠ ড্রিলে পাম্প চালু করে পাইপলাইনে অত্যন্ত ক্ষিপ্র গতিতে পানি সরবরাহের নির্দেশ দিতে কোন কমান্ড ব্যবহার করা হয়?",
                    questionEn = "What verbal order triggers the pump operator to immediately charge water into the hose line?",
                    optionsBn = listOf("ব্রেক-ইন (Break-In)", "স্ট্যান্ড-বাই (Standby)", "অ্যাকশন রান", "লাইন অফ"),
                    optionsEn = listOf("Break-In", "Standby", "Action Run", "Line Off"),
                    correctIndex = 0,
                    explanationBn = "'ব্রেক-ইন' সিগন্যাল পাওয়া মাত্রই পাম্প অপারেটর লাইনের পানির ভালভ খুলে হোজে উচ্চচাপে প্রেশার প্রেরণ করেন।",
                    explanationEn = "'Break-In' is the tactical instruction to supply water immediately to the nozzle firefighting crew."
                ),
                QuizQuestion(
                    id = 405,
                    questionBn = "অগ্নি নির্বাপণে ব্যবহৃত অত্যন্ত বিশ্বস্ত ফায়ার টার্নআউট স্যুট বা কোট মূলত কয়টি স্তর বা লেয়ার নিয়ে গঠিত হয়?",
                    questionEn = "How many distinct thermal and barrier layers comprise a standard structural turnout fire suit?",
                    optionsBn = listOf("২টি স্তর", "৩টি স্তর (3 Layers)", "৪টি স্তর", "৫টি স্তর"),
                    optionsEn = listOf("2 Layers", "3 Layers", "4 Layers", "5 Layers"),
                    correctIndex = 1,
                    explanationBn = "টার্কআউট স্যুট ৩টি প্রধান স্তর দিয়ে তৈরি: বাইরের টেকসই থার্মাল শিল্ড, আর্দ্রতা প্রতিরোধী ব্যারিয়ার, এবং আরামদায়ক আস্তরণ স্তর।",
                    explanationEn = "Turnout suits feature 3 layers: a tough outer protective shell, a moisture barrier, and a thermal inner liner."
                ),
                QuizQuestion(
                    id = 406,
                    questionBn = "পজিティブ প্রেশার ভেন্টিলেশন (PPV) পদ্ধতিতে অগ্নি কবলিত ঘরের ধোঁয়া সরানোর মূল বৈজ্ঞানিক কুশল কী?",
                    questionEn = "What is the main operating concept of Positive Pressure Ventilation (PPV) fans in fires?",
                    optionsBn = listOf("ঘরের ভেতরের বাতাস চুষে নেওয়া", "বাহ্যিক শক্তিশালী ফ্যান দিয়ে ঘরের ভেতরে উচ্চচাপ সৃষ্টি করে ধোঁয়া অন্য দরজা বা পথ দিয়ে বাইরে ঠেলে দেওয়া (Positive blowout)", "ভেতরে কার্বন সিলিন্ডার বিস্ফোরিত করা", "পানি ছিটিয়ে ধোঁয়াকে নিচে নামানো"),
                    optionsEn = listOf("Sucking internal air out", "Using an external high-velocity fan to create positive pressure inside and push smoke out through a selected exit", "Detonating carbon packs inside", "Using water fog to cool smoke"),
                    correctIndex = 1,
                    explanationBn = "পিপিভি ফ্যান প্রধান প্রবেশদ্বারে রেখে বাতাস দেয় যা ঘরের ভেতরের ধোঁয়া ও উত্তপ্ত হাওয়াকে খোলা দরজা বা জানালা দিয়ে দূরে চালিত করে।",
                    explanationEn = "PPV forces fresh air inside, creating positive pressure that sweeps toxic smoke out of a designated exit vent."
                ),
                QuizQuestion(
                    id = 407,
                    questionBn = "ফায়ার হোজের একটি অত্যন্ত সাধারণ কুণ্ডলী যা কুপলিংটি বাইরের দিক দিয়ে রেখে গোল করে জড়ানো হয় তাকে কী বলে?",
                    questionEn = "What is the standard hose roll that rolls outwards from one end, leaving the coupler on the outer circumference?",
                    optionsBn = listOf("ফ্ল্যাট রোল (Flat Roll)", "ডাচ রোল (Dutch Roll)", "রিং রোল", "ভার্টিকাল রোল"),
                    optionsEn = listOf("Flat Roll", "Dutch Roll", "Ring Roll", "Vertical Roll"),
                    correctIndex = 0,
                    explanationBn = "ফ্ল্যাট রোল হলো হোজের সবচেয়ে সহজ সাধারণ কুণ্ডলী। এতে ভাঁজ ছাড়া এক মাথা থেকে বৃত্তাকারে গোটানো হয়।",
                    explanationEn = "The Flat Roll is a classic, single-spiral layout starting from the male coupling outward to the female end."
                ),
                QuizQuestion(
                    id = 408,
                    questionBn = "সাহসিকতাপূর্ন ও অসীম আত্মত্যাগের অবদানের স্বীকৃতিস্বরূপ বাংলাদেশ ফায়ার সার্ভিসে কয়টি সম্মানজনক রাষ্ট্রীয় পদক রয়েছে?",
                    questionEn = "How many prestigious state medals are awarded for service excellence in Bangladesh FSCD?",
                    optionsBn = listOf("৩টি", "৪টি", "৫টি (5 Medals)", "৭টি"),
                    optionsEn = listOf("3 Medals", "4 Medals", "5 Medals", "7 Medals"),
                    correctIndex = 2,
                    explanationBn = "ফায়ার সার্ভিসে সাহসিকতা পদক, রাষ্ট্রপতির ম্যাডাল, বিশেষ সেবা পদকসহ ৫টি রাষ্ট্রীয় গৌরবময় মেডেল দেওয়া হয়।",
                    explanationEn = "There are exactly 5 recognized state with distinctive citations for valor, merit, and long commitment."
                ),
                QuizQuestion(
                    id = 409,
                    questionBn = "ফায়ার ফাইটাররা অগ্নিকাণ্ডের মাঠে পরিহিত বিশেষ পোশাক ও প্যান্ট সেটকে তাদের পরিভাষায় কী ডাকে?",
                    questionEn = "What is the official industry nomenclature for structural firefighter protective gear sets?",
                    optionsBn = listOf("টার্নআউট গিয়ার (Turnout Gear / Turnout Suit)", "ফায়ার কমব্যাট ট্রাম্প", "পোলার গার্ড স্যুট", "সুরক্ষা চোলি"),
                    optionsEn = listOf("Turnout Gear / Turnout Suit", "Fire Combat Trump", "Polar Guard Suit", "Protective Choli"),
                    correctIndex = 0,
                    explanationBn = "এই পোশাককে সাধারণভাবে 'টার্নআউট গিয়ার' বা 'বাংকার গিয়ার' বলা হয়, যা মারাত্মক উত্তাপ থেকে ৯৫% ত্বক সুরক্ষা দেয়।",
                    explanationEn = "Standard field protector wear consists of a turnout coat and trousers tailored for high thermal combat environments."
                ),
                QuizQuestion(
                    id = 410,
                    questionBn = "নজলে উচ্চচাপে পানি নির্গমনের প্রভাবে সৃষ্ট ভয়াবহ পেছনের ধাক্কা (Nozzle Recall) সামলাতে হাতের পজিশন কেমন হতে হবে?",
                    questionEn = "To absorb nozzle backup reactions effectively, how should a firefighter position their body?",
                    optionsBn = listOf("পিছনে হেলে দাঁড়াতে হবে", "সোজা দাঁড়িয়ে সামনের পা শক্ত করে বডি ব্যালেন্স নিয়ে শক্ত করে নজল ধরতে হবে (Firm lean stance)", "মাটির ওপর শুয়ে পড়তে হবে", "নজল আলতো করে এক হাত দিয়ে ধরে রাখতে হবে"),
                    optionsEn = listOf("Lean backyard", "Stand upright leaning forward, locking front leg into soil firmly", "Lay completely flat on floor", "Hold nozzle loosely with one hand"),
                    correctIndex = 1,
                    explanationBn = "নজলে পানির তীব্র গতি ধাক্কা দেয়। তাই সামনের পা শক্ত করে গেড়ে, হোজের পাইপটি কোমর বা কনুইয়ের গ্রিপে রেখে ধরে থাকা আবশ্যক।",
                    explanationEn = "Firefighters must plant their feet in an athletic forward posture to balance the rearward thrust of high-pressure water."
                ),
                QuizQuestion(
                    id = 411,
                    questionBn = "Reflecting high-respiration atmosphere or toxic gases, what is the core gear back-worn to rescue targets inside fire structures safely?",
                    questionEn = "Which respirator unit is essential back-carried gear for entering toxic, smoke-filled structures?",
                    optionsBn = listOf("SCBA সেট (Self-Contained Breathing Apparatus)", "অক্সিজেন ফিল্টার মাস্ক", "এন-৯৫ রেসপিরেটর", "বায়ু রিমুভার প্যাক"),
                    optionsEn = listOf("SCBA Set", "Oxygen Filter Mask", "N95 Respirator", "Air Remover Pack"),
                    correctIndex = 0,
                    explanationBn = "এসসিবিএ সেট স্বয়ংসম্পূর্ণভাবে সিলিন্ডার থেকে ডুবুরির মতো শ্বাসযোগ্য পরিষ্কার বাতাস যোগান দেয় যা বিষাক্ত ধোঁয়া প্রতিরোধী।",
                    explanationEn = "An SCBA utilizes high-pressure breathing air cylinders to satisfy a firefighter's lung demands in toxic oxygen-starved zones."
                ),
                QuizQuestion(
                    id = 412,
                    questionBn = "ফায়ার টার্মিনাল ড্রিলে কলআউট সঞ্জাম বিকল বা ত্রুটিযুক্ত ঘোষণা করার আদর্শ টার্ম কোনটি?",
                    questionEn = "Which standard operational status indicates that an engine or equipment is damaged and not fit for duty?",
                    optionsBn = listOf("স্ট্যান্ড-বাই (Standby)", "আউট অফ সার্ভিস (Out of Service)", "লঞ্চ অফ", "ড্যামেজ লিস্ট"),
                    optionsEn = listOf("Standby", "Out of Service", "Launch Off", "Damage List"),
                    correctIndex = 1,
                    explanationBn = "'আউট অফ সার্ভিস' হলো অফিশিয়াল স্ট্যাটাস, যার অর্থ সংশ্লিষ্ট গাড়ি বা কোনো জীবন সাপেক্ষ সঞ্জাম এই মুহূর্তে অপারেশনে ব্যবহারের অনুপযোগী।",
                    explanationEn = "Calling a vehicle or specific life machinery Out of Service confirms it is down for repairs and unavailable for dispatch."
                ),
                QuizQuestion(
                    id = 413,
                    questionBn = "বাহিনীর কোনো সদস্যের জীবন উৎসর্গ বা অসীম নির্ভীকতার জন্য বাংলাদেশ সরকার কর্তৃক শীর্ষ রাষ্ট্রীয় পদক কোনটি?",
                    questionEn = "Which state medal evaluates the highest bravery and valor in action among fire fighters?",
                    optionsBn = listOf("দীর্ঘকালীন মেডেল", "রাষ্ট্রপতির বিশেষ সেবা মেডেল", "सरकारी साहसिकता पदक (State Gallantry Medal)", "মহাপরিচালক এক্সেলেন্সি অ্যাওয়ার্ড"),
                    optionsEn = listOf("Long-service medal", "President's special service medal", "State Gallantry Medal", "Director General's Medal of Excellence"),
                    correctIndex = 2,
                    explanationBn = "বীরত্ব ও জীবনের চরম ঝুঁকি নিয়ে মানুষ বাঁচানোর অবদানে শ্রেষ্ঠ বীরত্বসূচক 'সরকারি সাহসিকতা পদক' (State Gallantry Medal) দেওয়া হয়।",
                    explanationEn = "The State Gallantry Medal represents supreme honors awarded for extreme courage in life-threatening scenarios."
                ),
                QuizQuestion(
                    id = 414,
                    questionBn = "SCBA সিলিন্ডারের ভেতরে বাতাস কমে বিপৎসীমানায় নেমে আসলে কোন অটো-অ্যালার্ম বেজে সজাগ করে দেয়?",
                    questionEn = "What critical device warns a firefighter inside a smoke-filled building when their SCBA air runs dangerously low?",
                    optionsBn = listOf("লাল লাইট লাইট ফ্ল্যাশ", "ওয়ার্নিং হুইসেল সঙ্কেত (Low-air warning whistle / bell)", "মোবাইল ভাইব্রেশন টোন", "ডিজিটাল ভয়েস কল"),
                    optionsEn = listOf("Red light flash", "Warning Whistle (Low-air warning whistle / bell)", "Mobile vibration tone", "Digital voice call"),
                    correctIndex = 1,
                    explanationBn = "সিলিন্ডারের ভেতরের চাপ ৫০ বারের নিচে নেমে গেলে একটি মেটাল হুইসেল তীব্র বাঁশি বা ঘণ্টার শব্দে বাজতে শুরু করে ও বাইরে যাওয়ার সংকেত দেয়।",
                    explanationEn = "A mechanical warning whistle signals that cylinder pressure is near exhaustion, alerting the wearer to exit."
                ),
                QuizQuestion(
                    id = 415,
                    questionBn = "ফায়ার কর্মীদের মাসিক ঝুঁকি ভাতার স্কেল ও পরিমাণ মূলত কিসের মানদণ্ডে নির্ধারিত হয়ে থাকে?",
                    questionEn = "What determines the risk allowance scale and index for an active fire fighter?",
                    optionsBn = listOf("চাকরি পাওয়ার বছর", "কাজের ক্ষেত্র, স্টেশনের শ্রেণি (Class A, B, C) এবং সরকারি গেজেট নীতি", "উদ্ধার করা মানুষের সংখ্যা", "সদরের দূরত্ব"),
                    optionsEn = listOf("Year of recruitment", "Duties, Station class (Class A/B/C) and government gazette policies", "Total number of rescued victims", "Distance to headquarters"),
                    correctIndex = 1,
                    explanationBn = "স্টেশনের ধরণ ও ঝুঁকির গভীরতার প্রেক্ষিতে জাতীয় বেতন স্কেলের সাথে সংগতিপূর্ণ ঝুঁকি ভাতা সরকারি গেজেট অনুযায়ী দেয়া হয়।",
                    explanationEn = "Scaling aligns strictly to designated active posts, deployment hours and the risk class status of their station."
                )
            )
        ),
        TrainingModule(
            id = 5,
            titleBn = "জরুরি চিকিৎসা ও দৈনন্দিন কার্যক্রম",
            titleEn = "Emergency Medical Care & Daily Tasks",
            icon = "medical_services",
            descriptionBn = "হিট স্ট্রোক, ড্রেসিং, রক্তপাত দমন ও শ্বাসনালী পরিষ্কারের উপায়সহ স্টেশন এবং ট্রেনিং কমপ্লেক্সের দৈনন্দিন রুটিন।",
            descriptionEn = "Medical emergency protocols, hemorrahage defense, airway clearance, CPR, and typical work routines.",
            chapters = listOf(
                Chapter(
                    titleBn = "হিট স্ট্রোকের প্রাথমিক চিকিৎসা",
                    titleEn = "Heat Stroke First Aid",
                    contentBn = "অতিরিক্ত গরম আবহাওয়া বা ফায়ার টার্নআউটের নিচে শরীর অতিরিক্ত উত্তপ্ত হলে হিট স্ট্রোক হতে পারে।\n\nচিকিৎসা:\n• দ্রুত রোগীকে ঠাণ্ডা ও ছায়াময় স্থানে নিয়ে আসতে হবে।\n• গায়ের অতিরিক্ত কাপড় খুলে সারা শরীর ভেজা নরম সুতি কাপড় দিয়ে ক্রমাগত মুছতে হবে।\n• প্রচুর ফ্যান বা বাতাস দিতে হবে এবং মাথায় ঠাণ্ডা পানি ঢালতে হবে।\n• রোগী সম্পূর্ণ জ্ঞান ফিরে পেলে খাবার স্যালাইন বা ঠাণ্ডা পানি পান করাতে হবে।",
                    contentEn = "Prolonged exposure under heavy turnout suits can spark dangerous heat exhaustion or heat stroke.\n\nFirst Aid Steps:\n• Instantly transfer the casualty to a cool, shaded environment.\n• Loosen tight uniform layers and saturate undergarments with cool water.\n• Provide dynamic air fan circulation and apply cold ice packs to neck and armpits.\n• Administer oral rehydration salts only once consciousness is fully recovered."
                ),
                Chapter(
                    titleBn = "রক্তপাত বন্ধের উপায়",
                    titleEn = "Hemorrhage Management",
                    contentBn = "তীব্র রক্তক্ষরণ বন্ধ করা একজন উদ্ধারকারীর প্রথম দায়িত্ব:\n\n১. ডাইরেক্ট প্রেশার (Direct Pressure): জীবাণুমুক্ত গজ বা পরিষ্কার কাপড় দিয়ে অন্তত ৫-১০ মিনিট সরাসরি ক্ষতের স্থানে হাত দিয়ে শক্তভাবে চেপে ধরা।\n২. ক্ষতস্থান উঁচুতে রাখা: আক্রান্ত অঙ্গটি হৃদপিন্ডের লেভেলের চেয়ে উপরে তুলে ধরা।\n৩. টর্নিকোয়েট (Tourniquet): হাত বা পায়ে অতিরিক্ত রক্তক্ষরণ হাত দিয়ে চেপে বন্ধ না হলে ক্ষতের ২ ইঞ্চি ওপরে বেল্ট বা টর্নিকোয়েট শক্ত করে বাঁধতে হবে যেন রক্ত সরবরাহ সম্পূর্ণ অবরুদ্ধ হয় এবং মৃত্যুর ঝুঁকি এড়ানো যায়।",
                    contentEn = "Mitigating active blood loss is a premier triage priority:\n\n1. Direct Pressure: Placing sterile gauze over the bleeding point and pressing firmly for 5-10 minutes.\n2. Elevation: Propping the injured extremity above heart levels.\n3. Tourniquet: If high-velocity bleeding from limbs cannot be checked with direct pressure, secure a tourniquet tightly 2 inches above the wound to lock arterial flow."
                ),
                Chapter(
                    titleBn = "পোড়া ক্ষতের প্রাথমিক চিকিৎসা",
                    titleEn = "Burn Wound Management",
                    contentBn = "আগুনে পোড়া ক্ষতিগ্রস্তদের প্রাথমিক সুরক্ষার সুবর্ণ নিয়ম:\n\n• শীতল পানি প্রবাহ: অবিলম্বে ক্ষতস্থানে সাধারণ ঠাণ্ডা কলের পানি একটানা ১৫-২০ মিনিট ঢালতে হবে। এটি ত্বকের ভেতরের টিস্যুর উত্তাপ কমানোর একমাত্র কার্যকরী বিজ্ঞানভিত্তিক উপায়।\n• ক্ষতিকর ঘরোয়া টোটকা বর্জন: পোড়া ক্ষতে কখনো টুথপেস্ট, কেরোসিন, তেল, ঘি বা কোল্ড ক্রিম লাগানো যাবে না। এগুলো ইনফেকশন বৃদ্ধি করে।\n• ফোস্কা: পোড়া স্থানে ফোস্কা পড়লে তা সুই দিয়ে গলানো সম্পূর্ণ নিষিদ্ধ।",
                    contentEn = "Golden rules of first-line response for thermal burns:\n\n• Cold Water Flush: Saturate the burn site with continuous flowing tap water for 15-20 minutes to cease subsurface tissue cooking.\n• Avoid Home Remedies: Never layer toothpastes, kitchen greases, oils, or heavy cold creams. These seal heat in and accelerate bacterial infection.\n• Blisters: Absolutely do not pop or puncture developed fluid blisters."
                ),
                Chapter(
                    titleBn = "এফবিএও (FBAO)",
                    titleEn = "Foreign Body Airway Obstruction",
                    contentBn = "এফবিএও (Foreign Body Airway Obstruction) হলো শ্বাসনালীতে হঠাৎ কোনো শক্ত কণা আটকে সম্পূর্ণ শ্বাস বন্ধ হওয়া ও দম আটকে যাওয়া।\n\nচিকিৎসা (Heimlich Maneuver):\n• রোগীর পেছনে দাঁড়াতে হবে।\n• দুই হাত দিয়ে রোগীকে পেছন থেকে জড়িয়ে ধরে পেটের উপরিভাগে (নাভি থেকে বুক পিন্ডের মাঝে) দুই হাত লক করে একটি মুষ্টি তৈরি করতে হবে।\n• এরপর সজোরে ভেতরের দিকে এবং ঝাঁকিয়ে উপরের দিকে ৫ বার পুশ (Abdominal Thrusts) করতে হবে যতক্ষণ না আটকে থাকা বস্তুটি বের হয়ে আসে।",
                    contentEn = "FBAO occurs when a foreign object lodges in the larynx, choking the occupant.\n\nProcedure (Heimlich Maneuver):\n• Form a ballast position directly behind the choking sufferer.\n• Wrap your arms around their abdomen and make a fist above the navel but below the breastbone.\n• Administer forceful inward-and-upward abdominal thrusts 5 times repeatedly until the blockage dislodges."
                ),
                Chapter(
                    titleBn = "স্টেশনের দৈনন্দিন রুটিন",
                    titleEn = "Station Daily Schedule",
                    contentBn = "বাহিনীর সুশৃঙ্খল ভাবমূর্তি রক্ষায় ফায়ার স্টেশনে প্রতিদিন নিচের রুটিন কঠোরভাবে মানা হয়:\n\n• ভোর ০৫:০০: ঘুম থেকে জাগা, পিটি ও শারীরিক ব্যায়াম।\n• সকাল ০৮:০০: ইউনিফর্ম ও কিট রোল কল প্যারেড।\n• সকাল ০৯:০০ - ১১:০০: হোজ পাইপ, ল্যাডার বা পাম্পের প্রাকটিক্যাল ড্রিল।\n• দুপুর ০২:০০ - ০৪:০০: ফায়ার গাড়ি ও মালামাল রক্ষণাবেক্ষণ।\n• বিকাল ০৫:০০: স্পোর্টস এবং খেলাধুলা।\n• সন্ধ্যা ০৭:০০: ফায়ার সার্ভিস আইন ও সাধারণ জ্ঞানের শিক্ষামূলক ক্লাস।",
                    contentEn = "Stations operate with clockwork military precision follows every single day:\n\n• 05:00 AM: Wake up call, physical training (PT) or light jogging.\n• 08:00 AM: Active uniform inspection and formal Parade Roll Call.\n• 09:00 AM: Field tactical hose rolling, ladder, and pumping engine drills.\n• 02:00 PM: Station rig maintenance and equipment checks.\n• 05:00 PM: Functional athletic sports.\n• 07:00 PM: Operational lecture class in the primary hall."
                ),
                Chapter(
                    titleBn = "ট্রেনিং কমপ্লেক্সের দৈনন্দিন রুটিন",
                    titleEn = "Training Academy Routine",
                    contentBn = "ফায়ার সার্ভিস ট্রেনিং একাডেমিতে প্রশিক্ষণার্থীদের প্রশিক্ষণ সূচি নিয়মিত সকাল ৫:৩০ টা থেকে শুরু হয়। তাত্ত্বিক ও মাঠপর্যায়ের অনুশীলনের অংশ হিসেবে ৪টি কঠোর সেশন পরিচালিত হয়। সেশনগুলোর প্রথমাংশে ফায়ার টেকনিক্যাল নলেজ, অগ্নি বিজ্ঞান এবং শেষ অংশে প্র্যাকটিক্যাল ল্যাডার, ফায়ার ট্রেইল প্র্যাকটিস এবং কন্ডিশনিং ড্রাই ড্রিল করানো হয়ে থাকে।",
                    contentEn = "Training centers operate a highly intense regimen starting at 05:30 AM. Curriculums separate into 4 key daily blocks: physical load runs, technical equipment modules, mock casualty scenarios, and grueling tactical fire-room conditioning."
                ),
                Chapter(
                    titleBn = "CPR",
                    titleEn = "Cardiopulmonary Resuscitation",
                    contentBn = "হৃদযন্ত্র সচল রাখতে কৃত্রিম শ্বাস-প্রশ্বাসের গতি ও কার্ডিওপালমোনারি রিসাসিটেশন (CPR) অত্যন্ত গুরুত্বপূর্ন:\n\n• কম্প্রেশন স্থানাঙ্ক: আক্রান্ত ব্যক্তিকে শক্ত মেঝেতে শুইয়ে বুকের মাঝখানে হাত লক করতে হবে।\n• গতি: মিনিটে ১০০ থেকে ১২০ বার এবং ২ ইঞ্চি গভীর কম্প্রেশন প্রয়োগ করতে হবে।\n• অনুপাত: প্রতি ৩০ বার চেস্ট কম্প্রেশনের পর ২ বার মুখ দিয়ে কৃত্রিম শ্বাস দিতে হবে (৩০:২ অনুপাত)।",
                    contentEn = "CPR cycles prevent brain death during active cardiac arrest:\n\n• Posture: Casualties are loaded flat on a solid surface. Lock hands over sternum.\n• Compression Rate: Speed of 100-120 compressions per minute at 2 inches deep.\n• Dynamic Flow: 30 compressions followed by 2 immediate rescue breaths (ratio 30:2)."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 501,
                    questionBn = "প্রাপ্তবয়স্কদের সিপিআর (CPR) দেওয়ার সময় চেস্ট কম্প্রেশন ও ব্রিথিংয়ের সঠিক অনুপাত কত?",
                    questionEn = "What is the correct compression-to-breath ratio for adult CPR?",
                    optionsBn = listOf("১৫:২", "৩০:২", "৩০:৫", "৫০:২"),
                    optionsEn = listOf("15:2", "30:2", "30:5", "50:2"),
                    correctIndex = 1,
                    explanationBn = "প্রাপ্তবয়স্কদের ক্ষেত্রে প্রতি ৩০ টি বুক মালিশ বা চাপের পর ২ বার কৃত্তিম শ্বাস দিতে হয়।",
                    explanationEn = "Standard adult CPR cycles are always 30 chest compressions followed by 2 rescue breaths."
                ),
                QuizQuestion(
                    id = 502,
                    questionBn = "সিপিআর চেস্ট কম্প্রেশন করার সময় প্রতি মিনিটে গতিসীমা বা চাপ দেওয়ার রেট কত হওয়া বাঞ্ছনীয়?",
                    questionEn = "What is the ideal chest compression rate per minute during cardiopulmonary resuscitation (CPR)?",
                    optionsBn = listOf("৬০-৮০ বার", "৮০-১০০ বার", "১০০-১২০ বার (100-120 per min)", "১২০-১৫০ বার"),
                    optionsEn = listOf("60-80 per min", "80-100 per min", "100-120 per min", "120-150 per min"),
                    correctIndex = 2,
                    explanationBn = "মস্তিষ্কে কৃত্রিমভাবে নিয়মিত রক্তের চাপ ও সচলতা অব্যাহত রাখতে মিনিটে ১০০ থেকে ১২০ বার গতিতে চাপ দিতে হবে।",
                    explanationEn = "A rate of 100-120 compressions/minute maintains optimal passive circulation to vital organ tissues."
                ),
                QuizQuestion(
                    id = 503,
                    questionBn = "প্রাপ্তবয়স্ক রোগীদের বুক মালিশের সময় চেস্টে কতটুকু গভীরতায় চাপ প্রয়োগ করতে হবে?",
                    questionEn = "What is the certified minimum depth of chest compressions during adult CPR?",
                    optionsBn = listOf("১ ইঞ্চি", "২ ইঞ্চি (2 inches)", "৩ ইঞ্চি", "৪ ইঞ্চি"),
                    optionsEn = listOf("1 inch", "2 inches", "3 inches", "4 inches"),
                    correctIndex = 1,
                    explanationBn = "বুক চেপে রক্তকে পাম্প করাতে হলে অন্তত ২ ইঞ্চি (৫ সেমি) এবং সর্বোচ্চ ২.৪ ইঞ্চি গভীরতায় কম্প্রেশন দিতে হবে।",
                    explanationEn = "Compressions should penetrate around 2 to 2.4 inches deep to effectively pump oxygenated blood out of the cardiac muscle."
                ),
                QuizQuestion(
                    id = 504,
                    questionBn = "জরুরি ফার্স্ট এইড ও শ্বাসনালী পরিষ্কার অনুশীলনে 'FBAO' এর সম্পুর্ণ রূপ কী?",
                    questionEn = "What does the clinical abbreviation FBAO signify in primary emergency care?",
                    optionsBn = listOf("Fatal Brain Airway Operation", "Foreign Body Airway Obstruction (শ্বাসনালীতে বাহিরের কণার বাধা)", "First Breathing Action Order", "Fluids Blocking Airway Operation"),
                    optionsEn = listOf("Fatal Brain Airway Operation", "Foreign Body Airway Obstruction (Respiratory choking)", "First Breathing Action Order", "Fluids Blocking Airway Operation"),
                    correctIndex = 1,
                    explanationBn = "FBAO মানে শ্বাসনালীতে হঠাৎ কোনো শক্ত কণা বা খাদ্যকণা আটকে সম্পূর্ণ দম বন্ধ হয়ে যাওয়া।",
                    explanationEn = "FBAO stands for Foreign Body Airway Obstruction, which is a life-threatening choking condition."
                ),
                QuizQuestion(
                    id = 505,
                    questionBn = "শ্বাসনালীতে কোনো কণা আটকে দম বন্ধ হওয়া (Choking) ভিকটিমকে বাঁচাতে পেটের উপরিভাগে ঝাঁকিয়ে দেওয়া ম্যানুভারের নাম কী?",
                    questionEn = "Which physical lifesaving technique is executed to dislodge a foreign object choking a conscious victim?",
                    optionsBn = listOf("হেমলিক ম্যানুভার বা অ্যাবডোমিনাল থ্রাস্ট (Heimlich Maneuver / Abdominal Thrust)", "সিপিআর সাইকেল রান", "জ ট্রাস্ট ম্যানুভার", "ড্রেসিং প্যাড কম্প্রেশন"),
                    optionsEn = listOf("Heimlich Maneuver / Abdominal Thrust", "CPR cycle run", "Jaw-thrust maneuver", "Dressing pad compression"),
                    correctIndex = 0,
                    explanationBn = "পেছনের দিক থেকে জাপটে ধরে বুকের নিচে পেটে ভেতরের দিকে তীব্র পুশ করা হেমলিক ম্যানুভার বা অ্যাবডোমিনাল থ্রাস্ট নামে পরিচিত।",
                    explanationEn = "The Heimlich Maneuver applies sub-diaphragmatic abdominal thrusts to create sudden air pressure and eject the blockage."
                ),
                QuizQuestion(
                    id = 506,
                    questionBn = "শরীরের কোনো ত্বক আগুনে ক্ষতিগ্রস্ত বা পুড়ে গেলে তাৎক্ষণিক প্রথম ও স্বর্ণালী চিকিৎসা কোনটি?",
                    questionEn = "What is the critical first-aid treatment immediately after sustaining a thermal burn?",
                    optionsBn = listOf("ক্ষতস্থানে অবিলম্বে বরফ ঘষে নেওয়া", "পোড়া ক্ষতস্থানে কলের ঠাণ্ডা জল একটানা ১৫-২০ মিনিট ঢেলে শীতলীকরণ করা (Cold Water Flush for 15-20 mins)", "টুথপেস্ট বা অ্যান্টিসেপটিক ক্রিম মাখানো", "ভেজা ময়দা প্রলেপ মাখানো"),
                    optionsEn = listOf("Rub heavy ice chunks over burn", "Flush with continuous running cool tap water for 15-20 minutes", "Apply toothpaste or antiseptic cream instantly", "Layer wet flour over the wound"),
                    correctIndex = 1,
                    explanationBn = "১৫-২০ মিনিট জল প্রবাহের একমাত্র বিজ্ঞানসম্মত উদ্দেশ্য হলো চামড়ার গভীর স্তরের উত্তাপ পুরোপুরি কমানো যেন ভেতরকার কোষগুলো ক্ষতিগ্রস্ত না হয়।",
                    explanationEn = "Continuous flowing cool tap water rapidly absorbs lingering thermal energy from burns, preventing deep tissue damage."
                ),
                QuizQuestion(
                    id = 507,
                    questionBn = "আগুনে ঝলসানো ক্ষতস্থানে ফোস্কা (Blisters) পড়লে ফার্স্ট এইড ও চিকিৎসার বড় নিয়ম কোনটি?",
                    questionEn = "Regarding burn fluid blisters (Blisters), what is the mandatory first-aid and safety rule?",
                    optionsBn = listOf("সুই বা আলপিন দিয়ে ফোস্কা গলিয়ে ফেলা", "ফোস্কা নিজ দায়িত্বে একদম না ফাটানো বা আস্ত রাখা (Do not pop)", "ফোস্কা ছিঁড়ে ত্বকের কোষ বের করা", "ফোস্কা গরম সুঁই দিয়ে ফুঁটিয়ে তেল লাগানো"),
                    optionsEn = listOf("Puncture blisters instantly with a pin", "Leave blisters completely intact and do not pop", "Tear off the blister surface skin layer", "Sterilize blisters with hot needles and apply oil"),
                    correctIndex = 1,
                    explanationBn = "ফোস্কা চামড়াকে প্রাকৃতিক সুরক্ষা সিল বজায় রাখে। ফোস্কা গলিয়ে দিলে ক্ষতিকর ব্যকটেরিয়া সংক্রমণ ঘটে ও মারাত্মক ঘা হয়ে যায়।",
                    explanationEn = "Surgical or manual rupture of blisters exposing skin layers introduces infectious pathogons; they must stay intact."
                ),
                QuizQuestion(
                    id = 508,
                    questionBn = "ভিকটিমের কোনো অঙ্গের গভীর ক্ষত বা আর্টারিয়াল রগ ফেটে তীব্র ও অনিয়ন্ত্রিত রক্তক্ষরণ রুখতে ক্ষতের ওপরে বেল্ট বা ডোরি শক্ত করে বাঁধার নাম কী?",
                    questionEn = "What is the tension band device called that is secured around a limb to arrest severe, arterial blood loss?",
                    optionsBn = listOf("অ্যান্টিসেপটিক গজ ব্যান্ড", "টর্নিকোয়েট (Tourniquet)", "কোল্ড প্যাড বেল্ট", "প্রেশার রাস্টার"),
                    optionsEn = listOf("Antiseptic gauze band", "Tourniquet", "Cold pad belt", "Pressure raster"),
                    correctIndex = 1,
                    explanationBn = "টর্নিকোয়েট হলো এমন একটি ডিভাইস যা ক্ষতের ২ ইঞ্চি ওপরের হাড়ে তীব্র বাঁধনে ধমনীকে অবরুদ্ধ করে জীবন বাঁচায়।",
                    explanationEn = "A Tourniquet locks arterial flow in extremities during amputation/severe laceration, preventing critical hypovolemic shock."
                ),
                QuizQuestion(
                    id = 509,
                    questionBn = "বাহিনীর সুশৃঙ্খল চেইন জোরদারে ফায়ার স্টেশনগুলোতে নিয়মিত সকালের প্রধান রোল কল প্যারেড কখন শুরু হয়?",
                    questionEn = "At what time does the mandatory morning Roll Call Parade take place inside a fire station daily?",
                    optionsBn = listOf("ভোর ০৫:০০", "সকাল ০৮:০০ (08:00 AM)", "সকাল ১০:০০", "দুপুর ১২:০০"),
                    optionsEn = listOf("05:00 AM", "08:00 AM", "10:00 AM", "12:00 PM"),
                    correctIndex = 1,
                    explanationBn = "সকাল ঠিক ০৮:০০ টায় সমস্ত স্টেশনের কর্মীরা ইউনিফর্ম পরিহিত এবং ঝকঝকে কিট নিয়ে রোল কল করতে লাইনে দাঁড়িয়ে প্যারেড করেন।",
                    explanationEn = "At exactly 08:00 AM, the crew lines up in full inspectable uniform for active counting and duty distributions."
                ),
                QuizQuestion(
                    id = 510,
                    questionBn = "বাহিনীর রুটিন অনুযায়ী স্টেশনের প্রতিটি সদস্যের ভোর ০৫:০০ টায় প্রথম কর্মসূচি কোনটি?",
                    questionEn = "What is the very first scheduled task on a firefighter's daily routine at 05:00 AM?",
                    optionsBn = listOf("নাশতা নেওয়া", "ঘুম থেকে জাগরণ, পিটি বা শারীরিক ব্যায়াম (Wake up, PT / Exercises)", "পাম্পের গাড়ির তেল মাপা", "ক্লাসে বই পড়া"),
                    optionsEn = listOf("Breakfast serving", "Wake up call, light physical training and exercise", "Inspecting gas meters on cars", "Technical lecture hours"),
                    correctIndex = 1,
                    explanationBn = "ভোর ০৫:০০ টায় ফায়ার সার্ভিসের অগ্নিসেনারা বিছানা ছাড়েন এবং দীর্ঘ শারীরিক ফিটনেস ধরে রাখতে পিটি সেশনে সক্রিয় অংশ নেন।",
                    explanationEn = "The day initiates at 05:00 AM with physical conditioning drills (PT) mapping endurance limits."
                ),
                QuizQuestion(
                    id = 511,
                    questionBn = "বাইরে তীব্র তাপে কোনো উদ্ধারকারী শরীর অতিরিক্ত উত্তপ্ত হয়ে অচেতন হওয়াসহ হিট স্ট্রোক করলে সঠিক প্রাথমিক চিকিৎসা কী?",
                    questionEn = "Which first-aid protocol is most critical to assist a teammate with severe heat stroke?",
                    optionsBn = listOf("তীব্র গরম রুমে আটকে রাখা", "ছায়াযুক্ত ঠাণ্ডা জায়গায় আনা, পোশাক আলগা করা এবং শরীর ভিজে তরল কটন কাপড় দিয়ে ক্রমাগত মুছা ও মাথায় পানি ঢালা (Cool down, sponge with wet cloth)", "গরম চা বা কফি পান করানো", "বুকের ওপর তীব্র ঝাঁকুনি দেওয়া"),
                    optionsEn = listOf("Keep them in a warm locked room", "Transfer to cool shade, loosen garments, sponge body with cool water and pour cool water on head", "Force them to drink warm tea", "Perform heavy chest compressions"),
                    correctIndex = 1,
                    explanationBn = "হিট স্ট্রোকে দেহের তাপমাত্রা বিপদজনকভাবে ১০৪ ডিগ্রি ফারেনহাইটের বেশি যায়। তাই বাতাস দেওয়া ও গা ভেজা কাপড় দিয়ে মোছা প্রথম কাজ।",
                    explanationEn = "Bringing back safe core body temperatures via constant cool sponging and ventilation prevents multiorgan distress."
                ),
                QuizQuestion(
                    id = 512,
                    questionBn = "কার্ডিওপালমোনারি রিসাসিটেশন (CPR) সাইকেলে বুকের ওপর করা কম্প্রেশন প্রক্রিয়া মূলত কী চমৎকার কাজ করে?",
                    questionEn = "What primary mechanical function does chest compression perform during a CPR cycle?",
                    optionsBn = listOf("ফুসফুস থেকে জল বের করে দেয়", "হৃদযন্ত্র সচল করতে বাহ্যিক পাম্পিং দিয়ে অক্সিজেনযুক্ত রক্ত মাথায় ও দেহে কৃত্রিমভাবে সচল রাখে (Artificially circulates blood)", "হাড়কে মজবুত করে", "পাকস্থলীর খালি বাতাস তাড়ায়"),
                    optionsEn = listOf("Expels water from lungs", "Acts as an external pump to circulate oxygenated blood to the brain and organs", "Strengthens collarbones", "Drives pockets of stomach air out"),
                    correctIndex = 1,
                    explanationBn = "বুক চেপে আমরা হৃদপিণ্ডকে চেপে ধরি, যার ফলে রক্ত নালী হয়ে মস্তিষ্কে ও সূক্ষ্ম কোষে প্রবাহিত হয় ও ব্রেনকে জীবিত রাখে।",
                    explanationEn = "Rhythmic compressions duplicate the mechanical squeeze of heart beats, retaining blood flow to nervous systems."
                ),
                QuizQuestion(
                    id = 513,
                    questionBn = "হেমলিক ম্যানুভারে পেটে ঝাঁকিযুক্ত পুশ দেওয়ার সঠিক কম্পন বা রিদম চক্র কয়টি থ্রাস্ট নিয়ে গঠিত?",
                    questionEn = "How many consecutive abdominal thrusts constitute a single choking rescue cycle?",
                    optionsBn = listOf("৩টি থ্রাস্ট", "৫টি থ্রাস্ট (5 Thrusts)", "১০টি থ্রাস্ট", "১৫টি থ্রাস্ট"),
                    optionsEn = listOf("3 Thrusts", "5 Thrusts", "10 Thrusts", "15 Thrusts"),
                    correctIndex = 1,
                    explanationBn = "প্রতিটি চিল্ড বা অ্যাডাল্ট চক্রে পেটে ৫ বার ঝাঁকি দিয়ে ভেতরে ও উপরের দিকে সজোরে ধাক্কা দেওয়া হয় আটকে থাকা সঞ্জাম সরাতে।",
                    explanationEn = "Perform continuous up to 5 explosive sub-diaphragmatic thrusts in brief sequence to dislodge physical plugs."
                ),
                QuizQuestion(
                    id = 514,
                    questionBn = "যদি কোনো অঙ্গে অতিরিক্ত ক্ষতের ফলেই রক্তপাত হয়, তবে প্রেশার ছাড়াও দেহের কোন পজিশন রক্তপ্রবাহের বেগ বা ধীরতা বজায় রাখে?",
                    questionEn = "Together with direct pressure, what anatomical position check helps decelerate heavy arterial loss?",
                    optionsBn = listOf("ক্ষত স্থানটিকে পা দিয়ে নিচে চাপা", "ক্ষতযুক্ত হাত বা পা আক্রান্ত স্থানটিকে হৃদপিণ্ডের লেভেলের উঁচুতে তুলে ধরে রাখা (Elevating above heart level)", "ভিকটিমকে দাঁড় করিয়ে রাখা", "মৃদু ম্যাসাজ করা"),
                    optionsEn = listOf("Step on the wound", "Elevating the bleeding site above the level of the heart", "Keep the patient standing", "Gently massasing the site"),
                    correctIndex = 1,
                    explanationBn = "ক্ষত স্থানটিকে হার্ট লেভেলের উঁচুতে ধরলে মাধ্যাকর্ষণ বলের সুবাদের রক্তের চাপ বা বেগ কমে যায় এবং জমাট বাঁধতে সাহায্য করে।",
                    explanationEn = "Elevating wounded extremities utilizes gravity blocks to limit localized arterial pressure, easing coagulation."
                ),
                QuizQuestion(
                    id = 515,
                    questionBn = "স্টেশন কার্যক্রমে বাহিনীর সদস্যগণের জন্য সাধারণ জ্ঞান ও আইন শিক্ষাদানের ক্লাসরুম সেশন কখন বসে?",
                    questionEn = "At what time does the evening law and technical lecture session take place inside fire stations?",
                    optionsBn = listOf("দুপুর ০২:০০", "বিকাল ০৫:০০", "সন্ধ্যা ০৭:০০ (07:00 PM)", "রাত ০৯:০০"),
                    optionsEn = listOf("02:00 PM", "05:00 PM", "07:00 PM", "09:00 PM"),
                    correctIndex = 2,
                    explanationBn = "সন্ধ্যা ০৭:০০ টা থেকে স্টেশনে ক্লাস পরিচালন করা হয় যেখানে ফায়ার সার্ভিস আইন, নোটিস বা আধুনিক রণকৌশল পড়ানো হয়।",
                    explanationEn = "Lectures sit daily starting around 07:00 PM to update operational protocols, legal policies and general studies."
                )
            )
        ),
        TrainingModule(
            id = 6,
            titleBn = "ফায়ার প্রতিরোধ, রেশন ও নিরাপত্তা আইন",
            titleEn = "Fire Prevention, Laws & Leader Prep",
            icon = "gavel",
            descriptionBn = "রেশনের হারমালার তালিকা, ভবনের অগ্নিনিরাপত্তা কোড, ২০০৩ সালের ফায়ার আইন ও ডিজিটাল নিরাপত্তা কোডসমূহ।",
            descriptionEn = "Ration distributions, building fire proofing standards, crucial 2003 law guides, and vital health signs.",
            chapters = listOf(
                Chapter(
                    titleBn = "ইউনিট ভিত্তিক রেশনের পরিমাণ",
                    titleEn = "Ration Scales per Unit",
                    contentBn = "ফায়ার সার্ভিসের কর্মকর্তাদের কঠোর শারীরিক ও মানসিক ফিটনেস বজায় রাখতে প্রতি মাসে প্রতিটি ইউনিটে ভর্তুকিমূল্যে ও নির্ধারিত সরকারি মূল্যে রেশনের ব্যবস্থা রয়েছে:\n\n• চাল বা আটা: মাসিক নির্দিষ্ট কোটা (যেমন: ২০-৩০ কেজি)\n• সয়াবিন তেল: মাসিক পরিমাণ (যেমন: ৫-৮ লিটার)\n• ডাল, চিনি ও গুঁড়ো দুধের পারিবারিক রেশন সরবরাহ।\nএটি বাহিনীর কল্যাণে একটি অত্যন্ত যুগোপযোগী সমাজকল্যাণ প্রকল্প।",
                    contentEn = "To support high-energy fitness diets, firefighters are subsidized culinary essentials monthly:\n\n• Rice / Flour quota: Set at 20-30 kg per officer.\n• Cooking Oil: Assigned 5-8 liters monthly.\n• Split peas lentils, sugar and powdered milk packets at heavily capped rates."
                ),
                Chapter(
                    titleBn = "অগ্নি প্রতিরোধ ও নির্বাপণ",
                    titleEn = "Fire Prevention and Safety Codes",
                    contentBn = "ভবন সুরক্ষায় ৫টি গুরুত্বপূর্ণ বাধ্যতামূলক অগ্নি প্রতিরোধ ব্যবস্থা:\n\n১. ফায়ার এক্সটিংগুইশার (Extinguisher): প্রতি তলায় পরিমাণমতো ABC ড্রাই পাউডার সিলিন্ডার।\n২. পানির রিজার্ভার্স (Water Reserve): অগ্নিনির্বাপণের জন্য নির্ধারিত পৃথক ভূগর্ভস্থ পানির ট্যাংক।\n৩. ফায়ার এস্কেপ ল্যাডার (Escape Route): ভবনের বাইরে উন্মুক্ত লোহার বা কপার ফায়ারের মই।\n৪. অটোমেটিক ডিটেকটর ও হোজরিল সেট।",
                    contentEn = "Building code compliances include four primary fire prevention tools:\n\n1. ABC Dry Powder Extinguishers positioned on every floor within easy reach.\n2. Specialized underground water reservoir tanks holding exclusive fire reserves.\n3. Metal firescapes with standard clear escape passages.\n4. Automatic heat/smoke detectors linked directly to sounders."
                ),
                Chapter(
                    titleBn = "আইন ২০০৩ এর গুরুত্বপূর্ণ ধারা",
                    titleEn = "Crucial Clauses of Fire Act 2003",
                    contentBn = "বাংলাদেশ অগ্নি প্রতিরোধ ও নির্বাপণ আইন ২০০৩ দেশের ফায়ার ফাইটারদের জন্য সবচেয়ে শক্তিশালী আইনি হাতিয়ার:\n\n• ধারা ৪: ভবন ব্যবহারের পূর্বে মহাপরিচালক কর্তৃক বাধ্যতামূলক 'ছাড়পত্র' ও লাইসেন্স গ্রহণ।\n• ধারা ৭: প্রতি বছর ফায়ার সার্টিফিকেটের বাধ্যতামূলক নবায়ন বিধান।\n• ধারা ১৮: ঝুঁকিপূর্ণ বা ফায়ার সরঞ্জামহীন ভবনকে ভ্রাম্যমাণ আদালত বা মোবাইল কোর্টের মাধ্যমে তাত্ক্ষণিকভাবে 'বিপজ্জনক ভবন' ঘোষণা এবং সিলগালা করার ক্ষমতা প্রদান।",
                    contentEn = "The Emergency Fire Prevention & Extinction Act 2003 is the primary legal enforcement tool:\n\n• Section 4: Mandatory procurement of safety occupancy certificates/licenses.\n• Section 7: Enforces strict annual renewals of fire protection clearance reviews.\n• Section 18: Authority to declare buildings as 'Immediate Fire Hazard Zones' and execute closure seals under mobile courts."
                ),
                Chapter(
                    titleBn = "তথ্য নিরাপত্তা নিশ্চিত করতে ডিজিটাল নিরাপত্তা আইনের কতিপয় ধারা",
                    titleEn = "Digital Security Regulations",
                    contentBn = "বিভাগীয় শৃঙ্খলা ও জাতীয় নিরাপত্তা রক্ষায় ফায়ার সার্ভিসের অভ্যন্তরীণ তথ্য সুরক্ষায় নিম্নলিখিত তথ্য আইনগুলো মেনে চলা আবশ্যক:\n\n১. সামাজিক যোগাযোগ বা সোশ্যালে বিনা অনুমতিতে অধিদপ্তরের কোনো জরুরি কল শিট, ওয়ারলেস অডিও ক্লিপ বা যুদ্ধক্ষেত্রের গোপনীয় নথি শেয়ার করা আইনগত শাস্তিযোগ্য অপরাধ এবং চাকরির শৃঙ্খলা ভঙ্গের কারণ।\n২. দায়িত্ব পালনকালে কোনো স্পর্শকাতর দুর্ঘটনার ভিডিও প্রকাশ করে উত্তেজনা ছড়ানো আইন বিরুদ্ধ কাজ।",
                    contentEn = "To protect national data security, active personnel must verify digital policies:\n\n1. Uploading private emergency call sheets, tactical radio voice transmissions, or active incident reports to social channels is a legal violation and constitutes ground for dismissal.\n2. Dispatching unauthorized gore videos of burning victims or graphic scenes is strictly outlawed."
                ),
                Chapter(
                    titleBn = "ভাইটাল সাইন",
                    titleEn = "Vital Signs Medical Checks",
                    contentBn = "উদ্ধারকালে ভিকটিমের জীবনের তাৎক্ষণিক পরিস্থিতি ও গভীরতা নির্ণয়ে ৪টি ভাইটাল সাইন পরীক্ষা করা জরুরি:\n\n১. দেহের তাপমাত্রা (Body Temperature): স্বাভাবিক তাপমাত্রা ৯৮.৬ ডিগ্রি ফারেনহাইট।\n২. পালস রেট (Pulse Rate): প্রতি মিনিটে ৬০ থেকে ১০০ বার হৃদস্পন্দন হওয়া স্বাভাবিক।\n৩. রেসপিরেটরি রেট (Respiration Rate): প্রতি মিনিটে ১২ থেকে ২০ বার শ্বাস-প্রশ্বাস নেওয়া।\n৪. ব্লাড প্রেশার (Blood Pressure): সিস্টোলিক ১২০ ও ডায়াস্টোলিক ৮০ মি.মি.।",
                    contentEn = "Triage medical rescue is initiated by monitoring four fundamental vital signs:\n\n1. Body Temperature: Warmth scale reflecting physiological homeostasis (normal 98.6°F).\n2. Pulse rate: Normal 60-100 Beats Per Minute (BPM).\n3. Respiration rate: standard 12-20 breaths per minute.\n4. Base Blood Pressure: reference 120/80 mmHg."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = 601,
                    questionBn = "বাংলাদেশ অগ্নি প্রতিরোধ ও নির্বাপণ আইনটি কত সালে প্রণয়ন করা হয়?",
                    questionEn = "In which year was the Bangladesh Fire Prevention & Extinction Act enacted?",
                    optionsBn = listOf("১৯৯৯", "২০০১", "২০০৩ (Year 2003)", "২০১০"),
                    optionsEn = listOf("1999", "2001", "2003", "2010"),
                    correctIndex = 2,
                    explanationBn = "আইনটি ২০০৩ সালে প্রণীত হয়, যা ভবন নির্মাণ এবং অগ্নি প্রতিরোধের অন্যতম মূল চালিকাশক্তি।",
                    explanationEn = "The Act was successfully enacted in 2003, establishing modern fire prevention standards."
                ),
                QuizQuestion(
                    id = 602,
                    questionBn = "অগ্নি আইন ২০০৩ এর কত ধারা মোতাবেক বাণিজ্যিক বা নির্দিষ্ট উচ্চতার যে কোনো ভবন ব্যবহারের পূর্বে মহাপরিচালক কর্তৃক ছাড়পত্র ও লাইসেন্স গ্রহণ বাধ্যতামূলক?",
                    questionEn = "Under which section of the Fire Act 2003 must a building owner procure a safety occupancy license/clearance first?",
                    optionsBn = listOf("ধারা ৪ (Section 4)", "ধারা ৭", "ধারা ১০", "ধারা ১৮"),
                    optionsEn = listOf("Section 4", "Section 7", "Section 10", "Section 18"),
                    correctIndex = 0,
                    explanationBn = "ধারা ৪ অনুযায়ী যে কোনো গুরুত্বপূর্ণ আবাসিক বা কমার্শিয়াল ভবন চালুর আগে ফায়ার সার্ভিসের মহাপরিচালকের ছাড়পত্র (Occupancy License) আবশ্যক।",
                    explanationEn = "Section 4 dictates that all high-risk multi-story structures must obtain official clearance before starting operations."
                ),
                QuizQuestion(
                    id = 603,
                    questionBn = "ফায়ার নিরাপত্তা ছাড়পত্রের লাইসেন্স প্রতি বছর আইনানুযায়ী কত ধারা মোতাবেক নবায়ন ফিস জমা দিয়ে নবায়ন বিধান করা বাধ্যতামূলক?",
                    questionEn = "Which section of the 2003 Act mandates strict annual licenses renewal of the safety occupancy permit?",
                    optionsBn = listOf("ধারা ৪", "ধারা ৭ (Section 7)", "ধারা ১২", "ধারা ১৮"),
                    optionsEn = listOf("Section 4", "Section 7", "Section 12", "Section 18"),
                    correctIndex = 1,
                    explanationBn = "ধারা ৭ আইন মোতাবেক অগ্নি ছাড়পত্রের লাইসেন্সটি প্রতি বছর বিধি দ্বারা নির্ধারিত নবায়ন ফিস সাপেক্ষে নবায়ন করার কঠোর বাধ্যবাধকতা রয়েছে।",
                    explanationEn = "Section 7 requires structures to annually renew their license by verifying code compliance protocols."
                ),
                QuizQuestion(
                    id = 604,
                    questionBn = "আইন ২০০৩ এর কত ধারা অনুযায়ী ভ্রাম্যমাণ মোবাইল কোর্ট কোনো ত্রুটিযুক্ত ভবনকে সরাসরি ‘বিপজ্জনক ভবন’ হিসেবে সিলগালা করার আইনি ক্ষমতা পায়?",
                    questionEn = "Which section of the Fire Act 2003 empowers mobile courts to declare defective structures as 'dangerous' and seal them?",
                    optionsBn = listOf("ধারা ৭", "ধারা ৯", "ধারা ১৫", "ধারা ১৮ (Section 18)"),
                    optionsEn = listOf("Section 7", "Section 9", "Section 15", "Section 18"),
                    correctIndex = 3,
                    explanationBn = "আইনের ধারা ১৮ অনুযায়ী ঝুঁকিপূর্ণ ভবন চিহ্নিত করে ভ্রাম্যমাণ আদালতের ক্ষমতা সাপেক্ষে লাইসেন্স বাতিল বা সিলগালা করার ক্ষমতা অর্পিত আছে।",
                    explanationEn = "Section 18 guides legal enforcement to secure and close buildings that fail fire protection rules."
                ),
                QuizQuestion(
                    id = 605,
                    questionBn = "একজন সুস্থ প্রাপ্তবয়স্ক মানুষের পালস রেট মিনিটে আনুমানিক কতবার স্পন্দন হওয়া স্বাভাবিক হিসেবে ধরা হয়?",
                    questionEn = "What is the certified normal resting pulse rate range (beats per minute) for a healthy adult?",
                    optionsBn = listOf("৪০ - ৬০ বার", "৬০ - ১০০ বার (60-100 BPM)", "১০০ - ১৪০ বার", "১৫০ বার"),
                    optionsEn = listOf("40 - 60 BPM", "60 - 100 BPM", "100 - 140 BPM", "150 BPM"),
                    correctIndex = 1,
                    explanationBn = "প্রাপ্তবয়স্ক সুস্থ মানুষের বিশ্রামকালীন হৃদস্পন্দন প্রতি মিনিটে ৬০ থেকে ১০০ বার হওয়া স্বাভাবিক ভাইটাল সাইন।",
                    explanationEn = "A rating between 60 to 100 Beats Per Minute (BPM) signifies healthy cardiac function."
                ),
                QuizQuestion(
                    id = 606,
                    questionBn = "সুস্থ মানুষের দেহের স্বাভাবিক তাপমাত্রা আনুমানিক কত ডিগ্রি ফারেনহাইট হয়ে থাকে?",
                    questionEn = "What is the normal core body temperature of a healthy human being in Fahrenheit?",
                    optionsBn = listOf("৯৫.৪ ডিগ্রি ফারেনহাইট", "৯৮.৬ ডিগ্রি ফারেনহাইট (98.6 degrees F)", "১০০ ডিগ্রি ফারেনহাইট", "১০২.৪ ডিগ্রি ফারেনহাইট"),
                    optionsEn = listOf("95.4 degrees F", "98.6 degrees F", "100 degrees F", "102.4 degrees F"),
                    correctIndex = 1,
                    explanationBn = "স্বাভাবিক সুস্থ মানুষের মুখ গহ্বর বা বগলে মাপা শরীরের তাপমাত্রা সাধারণত ৯৮.৬ ডিগ্রি ফারেনহাইট বা ৩৭ ডিগ্রি সেলসিয়াস থাকে।",
                    explanationEn = "98.6°F is the baseline metabolic homeostasis temperature for human cellular environments."
                ),
                QuizQuestion(
                    id = 607,
                    questionBn = "বিশ্রামরত একজন সুস্থ মানুষের প্রতি মিনিটে স্বাভাবিক শ্বাস-প্রশ্বাসের গতি ও রেট গড়ে কত হওয়া চমৎকার?",
                    questionEn = "What is the average resting respiration rate (breaths per minute) of a healthy adult?",
                    optionsBn = listOf("৪ - ৮ বার", "১২ - ২০ বার (12-20 breaths per min)", "২৫ - ৩০ বার", "৪০ বার"),
                    optionsEn = listOf("4 - 8 breaths per min", "12 - 20 breaths per min", "25 - 30 breaths per min", "40 breaths per min"),
                    correctIndex = 1,
                    explanationBn = "সাধারণত একজন প্রাপ্তবয়স্ক মানুষ প্রতি মিনিটে ১২ থেকে ২০ বার স্বাভাবিকভাবে শ্বাস-প্রশ্বাস নিয়ে থাকেন।",
                    explanationEn = "A standard pattern of 12 to 20 respirations per minute satisfies normal lung gas exchange thresholds."
                ),
                QuizQuestion(
                    id = 608,
                    questionBn = "সুস্থ মানুষের পরিমাপকৃত আদর্শ সিস্টোলিক ও ডায়াস্টোলিক ব্লাড প্রেশার (রক্তচাপ) কত মি.মি. হিসেবে স্থির করা হয়েছে?",
                    questionEn = "What is the clinical reading for standard human Blood Pressure in millimeters of mercury (mmHg)?",
                    optionsBn = listOf("৮০ / ৫০ মি.মি.", "১২০ / ৮০ মি.মি. (120/80 mmHg)", "১৫০ / ১০০ মি.মি.", "১৬০ / ৫০ মি.মি."),
                    optionsEn = listOf("80 / 50 mmHg", "120 / 80 mmHg", "150 / 100 mmHg", "160 / 50 mmHg"),
                    correctIndex = 1,
                    explanationBn = "মানুষের রক্তচাপের আদর্শ মাপ হলো ১২০ সিস্টোলিক (হৃদপিণ্ডের সংকোচন) ও ৮০ ডায়াস্টোলিক (হৃদপিণ্ডের প্রসারণ)।",
                    explanationEn = "A baseline blood pressure reading of 120/80 mmHg is optimal for avoiding arterial tension."
                ),
                QuizQuestion(
                    id = 609,
                    questionBn = "বিভাগীয় চেইন ও তথ্য সুরক্ষায় ফায়ার সার্ভিসের অভ্যন্তরীণ জরুরি অডিও বা কাজের রেকর্ড সোশ্যালে বা ফেসবুকে বিনা অনুমতিতে শেয়ার করলে কী ধরণের পরিণতি হতে পারে?",
                    questionEn = "In terms of data policy, what are the disciplinary results of sharing official records or audio clips on social channels?",
                    optionsBn = listOf("পদোন্নতি ত্বরান্বিত হবে", "ডিপার্টমেন্টাল চরম শাস্তি ও অপরাধের কারণে চাকরিচ্যুত করা হতে পারে (Dismissal/Legal Sanction)", "যেকোনো সময় ছুটি মঞ্জুর হবে", "বেতন বোনাস বাড়বে"),
                    optionsEn = listOf("Accelerate rapid promotion", "Major departmental penalties, job dismissal, or legal prosecution", "Granting soft vacation terms", "Scale bonus jumps"),
                    correctIndex = 1,
                    explanationBn = "বাহিনীর তথ্য অনুমতি ছাড়া প্রকাশ চরম শৃঙ্খলা ভঙ্গের নামান্তর, যা চাকরি বিধি ও ডিজিটাল আইন মোতাবেক অপরাধ বলে বিবেচিত হয়।",
                    explanationEn = "Unauthorized distribution of tactical or sensitive data is a serious breach of confidentiality and is subject to immediate dismissal."
                ),
                QuizQuestion(
                    id = 610,
                    questionBn = "বহুতল ভবনের প্রতিটি মেঝে বা তলায় অগ্নিনিরাপত্তা জোরদারে সবচেয়ে গতিশীল প্রাথমিক ও নির্ভরযোগ্য নির্বাপক কোনটি?",
                    questionEn = "What is the most versatile and reliable primary fire extinguisher recommended on every floor of high-rises?",
                    optionsBn = listOf("শুধু পানির রিজার্ভ পাইপ", "এবিসি ড্রাই কেমিক্যাল পাউডার সিলিন্ডার (ABC Dry Chemical Powder)", "ফোম বালতি র্যাক", "ভেজা বালি রাখার ড্রাম"),
                    optionsEn = listOf("Water reserve line only", "ABC Dry Chemical Powder Cylinders", "Foam bucket rack", "Wet sand drum boxes"),
                    correctIndex = 1,
                    explanationBn = "এবিসি শুকনো রাসায়নিক পাউডার কঠিন বস্তু, তরল বা বিদ্যুৎ যেকোনো প্রকার প্রাথমিক অগ্নিকান্ড নিভাতে চমৎকার কাজ করে।",
                    explanationEn = "ABC Multi-Purpose Dry Chemical extinguishers are the gold standard for tackling Class A, B, and C fires in corporate zones."
                ),
                QuizQuestion(
                    id = 611,
                    questionBn = "অগ্নি প্রতিরোধ চেইনে ভবনের বাইরে বসানো জরুরি লোহার বা কপার ইসকেপ নিষ্কাশন পথটিকে সাধারণ পরিভাষায় কী বলা হয়?",
                    questionEn = "What is the external emergency steel escape pathway of a building called?",
                    optionsBn = listOf("ফায়ার এস্কেপ ল্যাডার (Fire Escape Ladder)", "হোম বেল প্যাক", "ছাদ ডিল ড্রাম", "লাইন রানরোল"),
                    optionsEn = listOf("Fire Escape Ladder / Firescape", "Home bell pack", "Roof lease drum", "Line runroll"),
                    correctIndex = 0,
                    explanationBn = "ভবনে ভেতরে আগুন লাগলে এবং প্রধান সিঁড়ি ধোঁয়ায় অবরুদ্ধ হলে বাইরের ফায়ার এস্কেপ ল্যাডার দিয়েই নিরাপদে নিচে নামতে হয়।",
                    explanationEn = "A standard outdoor structural metal firescape allows occupants to bypass smoke-filled internal stairs during a fire emergency."
                ),
                QuizQuestion(
                    id = 612,
                    questionBn = "দমকল কর্মীদের সুষম শারীরিক প্রোটিন ও এনার্জি বজায় রাখতে সরকারি কল্যাণে ভর্তুকি মূল্যে কি বরাদ্দ সরবরাহ করা হয়ে থাকে?",
                    questionEn = "What nutrition benefit scheme subsidizes high-diet essentials monthly for active firefighters in Bangladesh?",
                    optionsBn = listOf("ফ্রি কসমেটিক সামগ্রী", "ভর্তুকি ও নির্ধারিত মূল্যের রেশন প্রকল্প (Subsidized Monthly Ration Quota)", "শুধু চা ও কফি কিট", "বিনামূল্যে ফলমূল"),
                    optionsEn = listOf("Free lifestyle cosmetics", "Subsidized Monthly Ration Quotas (Rice, Oil, Flour, Sugar, Lentils)", "Tea and coffee drink kits only", "Free organic fruits"),
                    correctIndex = 1,
                    explanationBn = "শারীরিক ফিটনেস ধরে রাখতে চাল, আটা, ডাল, চিনি ও তেল প্রভৃতি নিয়মিত কল্যাণমুখী রেশন কোটা অনুযায়ী বরাদ্দ দেয়া হয়।",
                    explanationEn = "Monthly heavily-subsidized ration quotas provide essential calories to offset the physical toll of extreme duty shifts."
                ),
                QuizQuestion(
                    id = 613,
                    questionBn = "ডিজিটাল ডিভাইসে সংবেদনশীল ঘটনার ভিডিও বিনা অনুমতিতে সরাসরি প্রচার করা ডিজিটাল নিরাপত্তা আইন ও বিভাগীয় আদেশ অনুযায়ী কী রূপ গণ্য হয়?",
                    questionEn = "Under digital security rules, live-broadcasting graphic incident videos without department clearing is termed:",
                    optionsBn = listOf("সাহসিকতার কাজ", "আইন ও বিভাগীয় শৃঙ্খলা বহির্ভূত শাস্তিযোগ্য অপরাধ (Punishable administrative/legal violation)", "সাধারণ মানবিক সাহায্য", "অফিশিয়াল দায়িত্ব"),
                    optionsEn = listOf("A brave act of journalism", "A punishable administrative and legal violation", "A gesture of casual help", "An official duty task"),
                    correctIndex = 1,
                    explanationBn = "দুর্ঘটনাস্থলে লাশের ভিডিও বা গোপন রাষ্ট্রীয় ওয়ারলেস কথোপকথন যত্রতত্র প্রচার করা কঠোরভাবে শাস্তিযোগ্য অপরাধ।",
                    explanationEn = "Distributing sensitive operational data or graphic casualty images online violates legal and professional conduct codes."
                ),
                QuizQuestion(
                    id = 614,
                    questionBn = "অগ্নি কন্ডিশনে ভবন অগ্নি নিভে যাওয়ার পর পুরো এলাকায় জরুরি পরিদর্শন মেলাবার কার্যক্রম ফায়ার কোডের কোন ধারায় পড়ে?",
                    questionEn = "Inspecting a structure thoroughly after extinguishing a fire to verify no hot spots remain is known as:",
                    optionsBn = listOf("টার্মিনাল সাইজ", "আইসোলেশন চেক", "ওভারহলিং ও পর্যবেক্ষণ (Overhauling and Watch)", "ডিজিটাল রান"),
                    optionsEn = listOf("Terminal scale", "Isolation check", "Overhauling and watch", "Digital run"),
                    correctIndex = 2,
                    explanationBn = "আগুন সম্পূর্ণ নিভে গেলেও কাঠের কয়লা ভেতরে জ্বলতে পারে। এটি খুঁজে বের করতে ছাই উল্টে পরীক্ষা করাকে ওভারহলিং বলে।",
                    explanationEn = "Overhauling systematically inspects structural debris to ensure localized smoldering spots are fully neutralized."
                ),
                QuizQuestion(
                    id = 615,
                    questionBn = "রেশনিং ডিস্ট্রিবিউশন তালিকায় চাল ও আটার জন্য কোন পরিমাপের কোটা সাধারণত প্রতি মাসে রাখা হয়ে থাকে?",
                    questionEn = "What is the typical scale of key grain allowances under standard monthly department rations?",
                    optionsBn = listOf("৫-১০ কেজি", "২০-৩০ কেজি (20-30 kg per officer)", "১০০ কেজি", "৫ কেজি"),
                    optionsEn = listOf("5-10 kg", "20-30 kg per officer", "100 kg", "5 kg"),
                    correctIndex = 1,
                    explanationBn = "বাহিনীর সুষম আহার ও পুষ্টিচক্রে চাল ও আটার কোটা সাধারণত মাসিক ২০ থেকে ৩০ কেজি নির্ধারণ করা থাকে।",
                    explanationEn = "Grain distribution scale supplies 20 to 30 kilograms of high-grade rice/flour to support physically demanding drills."
                )
            )
        )
    )
}
