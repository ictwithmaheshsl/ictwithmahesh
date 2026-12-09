package com.example.data

import com.example.model.CurriculumSection
import com.example.model.IctResource
import com.example.model.ResourceKind

object IctCurriculumCatalog {

    const val BASE_URL = "https://ictwithmahesh.online"
    const val YOUTUBE_URL = "https://www.youtube.com/@MaheshKodituwakku"
    const val PYTHON_CERT_URL = "https://ictwithmahesh.online/test"

    val allResources: List<IctResource> = listOf(
        // ==================== GRADE 10 ====================
        IctResource(
            id = "g10_short_notes",
            titleEn = "Grade 10 Short Notes",
            titleSi = "10 ශ්‍රේණිය කෙටි සටහන්",
            subtitleEn = "Complete O/L Grade 10 ICT unit summaries & key concepts",
            subtitleSi = "සා/පෙළ 10 ශ්‍රේණිය සම්පූර්ණ ICT පාඩම් කෙටි සටහන්",
            url = "$BASE_URL/ict10.html",
            pageSlug = "ict10.html",
            section = CurriculumSection.GRADE_10,
            kind = ResourceKind.NOTES,
            examLevel = "O/L",
            searchKeywords = listOf("grade 10", "notes", "ict10", "ol", "සටහන්", "10"),
        ),
        IctResource(
            id = "g10_database",
            titleEn = "Database Online Quiz",
            titleSi = "දත්ත පාදක (Database) ප්‍රශ්නාවලිය",
            subtitleEn = "Interactive DBMS, tables, primary keys & relational concepts quiz",
            subtitleSi = "දත්ත පාදක කළමනාකරණ පද්ධති සහ ප්‍රාථමික යතුරු ප්‍රශ්නාවලිය",
            url = "$BASE_URL/Database_Online_Quiz.html",
            pageSlug = "Database_Online_Quiz.html",
            section = CurriculumSection.GRADE_10,
            kind = ResourceKind.QUIZ,
            examLevel = "O/L",
            searchKeywords = listOf("database", "dbms", "quiz", "tables", "keys", "දත්ත පාදක"),
        ),
        IctResource(
            id = "g10_spreadsheets",
            titleEn = "Spreadsheets (Excel)",
            titleSi = "පැතුරුම්පත් (Spreadsheets)",
            subtitleEn = "Formulas, functions, cell references & chart practical guide",
            subtitleSi = "සූත්‍ර, ශ්‍රිත, කෝෂ යොමු සහ ප්‍රස්තාර පැතුරුම්පත් පාඩම්",
            url = "$BASE_URL/excel.html",
            pageSlug = "excel.html",
            section = CurriculumSection.GRADE_10,
            kind = ResourceKind.PRACTICAL,
            examLevel = "O/L",
            searchKeywords = listOf("excel", "spreadsheet", "formulas", "පැතුරුම්පත්"),
        ),
        IctResource(
            id = "g10_game",
            titleEn = "Interactive ICT Game",
            titleSi = "ICT ඉගෙනුම් ක්‍රීඩාව",
            subtitleEn = "Play and sharpen your O/L ICT fundamentals through gamified challenges",
            subtitleSi = "විනෝදජනක ක්‍රීඩා මඟින් ICT මූලධර්ම පුහුණු වන්න",
            url = "$BASE_URL/game.html",
            pageSlug = "game.html",
            section = CurriculumSection.GRADE_10,
            kind = ResourceKind.GAME,
            examLevel = "O/L",
            searchKeywords = listOf("game", "play", "quiz game", "ක්‍රීඩාව"),
        ),
        IctResource(
            id = "g10_lesson1_mcq",
            titleEn = "Lesson 1 MCQ Practice",
            titleSi = "1 වන පාඩම බහුවරණ ප්‍රශ්න (MCQ)",
            subtitleEn = "Targeted multiple-choice questions on Introduction to ICT",
            subtitleSi = "තොරතුරු හා සන්නිවේදන තාක්ෂණය හැඳින්වීම ඒකකයේ බහුවරණ ප්‍රශ්න",
            url = "$BASE_URL/mcq10.html",
            pageSlug = "mcq10.html",
            section = CurriculumSection.GRADE_10,
            kind = ResourceKind.QUIZ,
            examLevel = "O/L",
            searchKeywords = listOf("lesson 1", "mcq10", "mcq", "grade 10", "බහුවරණ"),
        ),

        // ==================== GRADE 11 ====================
        IctResource(
            id = "g11_short_notes",
            titleEn = "Grade 11 Short Notes",
            titleSi = "11 ශ්‍රේණිය කෙටි සටහන්",
            subtitleEn = "O/L Grade 11 programming, web design, multimedia & exam revision notes",
            subtitleSi = "සා/පෙළ 11 ශ්‍රේණිය ක්‍රමලේඛනය, වෙබ් සහ බහුමාධ්‍ය කෙටි සටහන්",
            url = "$BASE_URL/11_ict.html",
            pageSlug = "11_ict.html",
            section = CurriculumSection.GRADE_11,
            kind = ResourceKind.NOTES,
            examLevel = "O/L",
            searchKeywords = listOf("grade 11", "11_ict", "notes", "ol", "11 ශ්‍රේණිය", "සටහන්"),
        ),

        // ==================== GRADE 12 ====================
        IctResource(
            id = "g12_part01",
            titleEn = "Grade 12 — Part 01",
            titleSi = "12 ශ්‍රේණිය — පළමු කොටස",
            subtitleEn = "A/L core concepts: data representation, number systems & logic gates",
            subtitleSi = "උ/පෙළ 12 ශ්‍රේණිය මූලික සංකල්ප, සංඛ්‍යා පද්ධති සහ තාර්කික ද්වාර",
            url = "$BASE_URL/ict_12.html",
            pageSlug = "ict_12.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.NOTES,
            examLevel = "A/L",
            searchKeywords = listOf("grade 12", "part 1", "part 01", "ict_12", "al", "පළමු කොටස"),
        ),
        IctResource(
            id = "g12_part02",
            titleEn = "Grade 12 — Part 02",
            titleSi = "12 ශ්‍රේණිය — දෙවන කොටස",
            subtitleEn = "Operating systems, system architecture & structured ICT modules",
            subtitleSi = "මෙහෙයුම් පද්ධති, පරිගණක ආකෘති සහ දෙවන අදියරේ පාඩම් ඒකක",
            url = "$BASE_URL/12_ict.html",
            pageSlug = "12_ict.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.NOTES,
            examLevel = "A/L",
            searchKeywords = listOf("grade 12", "part 2", "part 02", "12_ict", "al", "දෙවන කොටස"),
        ),
        IctResource(
            id = "g12_osi",
            titleEn = "OSI 7-Layer Model",
            titleSi = "OSI ආකෘතිය (7 ස්ථර)",
            subtitleEn = "Open Systems Interconnection layers, protocols & data encapsulation",
            subtitleSi = "පරිගණක ජාල OSI ස්ථර 7, ප්‍රොටෝකෝල සහ දත්ත සම්ප්‍රේෂණය",
            url = "$BASE_URL/osi.html",
            pageSlug = "osi.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.NETWORK,
            examLevel = "A/L",
            searchKeywords = listOf("osi", "layers", "network", "tcp", "ජාල", "ආකෘතිය"),
        ),
        IctResource(
            id = "g12_ip_address",
            titleEn = "IP Addressing & Subnetting",
            titleSi = "IP ලිපිනකරණය (IP Address)",
            subtitleEn = "IPv4 classes, CIDR notation, subnet masks & host calculations",
            subtitleSi = "IPv4 පන්ති, උපජාල ආවරණ (Subnetting) සහ IP ලිපින ගණනය කිරීම්",
            url = "$BASE_URL/ipadd.html",
            pageSlug = "ipadd.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.NETWORK,
            examLevel = "A/L",
            searchKeywords = listOf("ip", "ipadd", "subnet", "cidr", "ipv4", "network", "ලිපින"),
        ),
        IctResource(
            id = "g12_encryption",
            titleEn = "Data Encryption & Security",
            titleSi = "දත්ත සංකේතනය (Data Encryption)",
            subtitleEn = "Symmetric & asymmetric ciphers, public keys & information security",
            subtitleSi = "සමමිතික හා අසමමිතික සංකේතන ක්‍රම සහ තොරතුරු ආරක්ෂාව",
            url = "$BASE_URL/ancript.html",
            pageSlug = "ancript.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.NETWORK,
            examLevel = "A/L",
            searchKeywords = listOf("encryption", "ancript", "cryptography", "security", "සංකේතනය"),
        ),
        IctResource(
            id = "g12_dfd",
            titleEn = "Data Flow Diagrams (DFD)",
            titleSi = "දත්ත ප්‍රවාහ සටහන් (DFD)",
            subtitleEn = "Context diagrams, Level-0 DFDs, processes, stores & external entities",
            subtitleSi = "පද්ධති විශ්ලේෂණය සඳහා සන්දර්භ සටහන් සහ දත්ත ප්‍රවාහ සටහන්",
            url = "$BASE_URL/dfd.html",
            pageSlug = "dfd.html",
            section = CurriculumSection.GRADE_12,
            kind = ResourceKind.PRACTICAL,
            examLevel = "A/L",
            searchKeywords = listOf("dfd", "data flow", "systems analysis", "දත්ත ප්‍රවාහ"),
        ),

        // ==================== GRADE 13 ====================
        IctResource(
            id = "g13_sql",
            titleEn = "SQL Queries & Databases",
            titleSi = "SQL දත්ත සමුදා විමසුම්",
            subtitleEn = "SELECT, JOIN, GROUP BY, DDL & DML statements for A/L ICT",
            subtitleSi = "උ/පෙළ දත්ත සමුදා නිර්මාණය සහ SQL විමසුම් ප්‍රායෝගික පාඩම්",
            url = "$BASE_URL/sql.html",
            pageSlug = "sql.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.CODING,
            examLevel = "A/L",
            searchKeywords = listOf("sql", "database", "query", "select", "join", "දත්ත සමුදා"),
        ),
        IctResource(
            id = "g13_html_css",
            titleEn = "HTML & CSS Web Development",
            titleSi = "HTML/CSS වෙබ් සංවර්ධනය",
            subtitleEn = "Semantic HTML5 markup, forms, tables & modern CSS styling",
            subtitleSi = "වෙබ් පිටු නිර්මාණය, HTML ටැග්, පෝරම සහ CSS රටාකරණය",
            url = "$BASE_URL/ict_al_2026_html_css.html",
            pageSlug = "ict_al_2026_html_css.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.CODING,
            examLevel = "A/L",
            searchKeywords = listOf("html", "css", "web", "2026", "වෙබ්"),
        ),
        IctResource(
            id = "g13_python",
            titleEn = "Python Programming",
            titleSi = "Python ක්‍රමලේඛනය",
            subtitleEn = "A/L Python algorithms, loops, lists, functions & file handling",
            subtitleSi = "උ/පෙළ Python ඇල්ගොරිතම, ශ්‍රිත, ලැයිස්තු සහ ගොනු හැසිරවීම",
            url = "$BASE_URL/alpython.html",
            pageSlug = "alpython.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.CODING,
            examLevel = "A/L",
            searchKeywords = listOf("python", "phyton", "alpython", "coding", "ක්‍රමලේඛනය"),
        ),
        IctResource(
            id = "g13_php",
            titleEn = "PHP Server-Side Scripting",
            titleSi = "PHP සර්වර් ක්‍රමලේඛනය",
            subtitleEn = "Dynamic web pages, GET/POST forms & MySQL connectivity with PHP",
            subtitleSi = "ගතික වෙබ් අඩවි, පෝරම දත්ත සහ MySQL සම්බන්ධතාවය (PHP)",
            url = "$BASE_URL/php_php.html",
            pageSlug = "php_php.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.CODING,
            examLevel = "A/L",
            searchKeywords = listOf("php", "php_php", "server", "mysql", "backend"),
        ),
        IctResource(
            id = "g13_er",
            titleEn = "ER & EER Diagrams",
            titleSi = "ER සටහන් (Entity-Relationship)",
            subtitleEn = "Entities, attributes, cardinality ratios & relational schema mapping",
            subtitleSi = "භූතාර්ථ, උපලක්ෂණ, සම්බන්ධතා සහ ER සටහන් ඇඳීම",
            url = "$BASE_URL/er.html",
            pageSlug = "er.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.PRACTICAL,
            examLevel = "A/L",
            searchKeywords = listOf("er", "eer", "entity", "relationship", "diagram", "database"),
        ),
        IctResource(
            id = "g13_further_ai",
            titleEn = "Further Trends & AI",
            titleSi = "නව ප්‍රවණතා සහ කෘත්‍රිම බුද්ධිය (AI)",
            subtitleEn = "Artificial Intelligence, intelligent agents & emerging ICT trends",
            subtitleSi = "කෘත්‍රිම බුද්ධිය, බුද්ධිමත් නියෝජිතයන් සහ අනාගත ICT ප්‍රවණතා",
            url = "$BASE_URL/ai.html",
            pageSlug = "ai.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.NOTES,
            examLevel = "A/L",
            searchKeywords = listOf("further", "ai", "artificial intelligence", "trends", "නව ප්‍රවණතා"),
        ),
        IctResource(
            id = "g13_ecommerce",
            titleEn = "E-Commerce Systems",
            titleSi = "විද්‍යුත් වාණිජ්‍යය (E-Commerce)",
            subtitleEn = "B2B, B2C, C2C business models, e-payments & digital marketplaces",
            subtitleSi = "විද්‍යුත් ව්‍යාපාර ආකෘති, මාර්ගගත ගෙවීම් සහ ආරක්ෂිත ගනුදෙනු",
            url = "$BASE_URL/ecom.html",
            pageSlug = "ecom.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.NOTES,
            examLevel = "A/L",
            searchKeywords = listOf("ecommerce", "e-commerce", "ecom", "business", "වාණිජ්‍යය"),
        ),
        IctResource(
            id = "g13_iot",
            titleEn = "Internet of Things (IoT)",
            titleSi = "අන්තර්ජාලය හා බැඳුණු දේ (IoT)",
            subtitleEn = "Sensors, actuators, Arduino/microcontrollers & smart automation",
            subtitleSi = "සංවේදක, ක්‍රියාකාරක, Arduino සහ ස්මාර්ට් පද්ධති නිර්මාණය",
            url = "$BASE_URL/iot.html",
            pageSlug = "iot.html",
            section = CurriculumSection.GRADE_13,
            kind = ResourceKind.PRACTICAL,
            examLevel = "A/L",
            searchKeywords = listOf("iot", "arduino", "sensors", "smart", "සංවේදක"),
        ),

        // ==================== MCQ BANK ====================
        IctResource(
            id = "mcq_ol",
            titleEn = "O/L MCQ Paper Practice",
            titleSi = "සා/පෙළ (O/L) බහුවරණ ප්‍රශ්න පත්‍ර",
            subtitleEn = "G.C.E. O/L ICT interactive MCQ practice & instant self-evaluation",
            subtitleSi = "අ.පො.ස. සාමාන්‍ය පෙළ ICT බහුවරණ ප්‍රශ්න පුහුණු පද්ධතිය (2026)",
            url = "$BASE_URL/2026.html",
            pageSlug = "2026.html",
            section = CurriculumSection.MCQ,
            kind = ResourceKind.QUIZ,
            examLevel = "O/L",
            searchKeywords = listOf("ol", "o/l", "2026", "mcq", "exam", "සාමාන්‍ය පෙළ", "බහුවරණ"),
        ),
        IctResource(
            id = "mcq_al",
            titleEn = "A/L MCQ Question Bank",
            titleSi = "උ/පෙළ (A/L) බහුවරණ ප්‍රශ්න බැංකුව",
            subtitleEn = "Randomized 50-question A/L ICT exam simulator covering all competencies",
            subtitleSi = "උ/පෙළ විෂය නිර්දේශයේ සියලු ඒකක ආවරණය කරන බහුවරණ ප්‍රශ්න බැංකුව",
            url = "$BASE_URL/mcq.html",
            pageSlug = "mcq.html",
            section = CurriculumSection.MCQ,
            kind = ResourceKind.QUIZ,
            examLevel = "A/L",
            searchKeywords = listOf("al", "a/l", "mcq", "exam", "paper", "උසස් පෙළ", "බහුවරණ"),
        ),

        // ==================== PYTHON CERTIFICATE ====================
        IctResource(
            id = "portal_python_cert",
            titleEn = "Python Certificate Exam",
            titleSi = "Python සහතිකපත් විභාගය",
            subtitleEn = "Take the online Python assessment & earn your certificate on ictwithmahesh.online",
            subtitleSi = "මාර්ගගත Python පරීක්ෂණයට මුහුණ දී ඔබේ සහතිකපත ලබාගන්න",
            url = PYTHON_CERT_URL,
            pageSlug = "/test",
            section = CurriculumSection.CERTIFICATE,
            kind = ResourceKind.CERTIFICATE,
            examLevel = "ALL",
            searchKeywords = listOf("python", "certificate", "test", "exam", "සහතිකපත"),
        ),

        // ==================== VIDEO LINKS ====================
        IctResource(
            id = "portal_youtube_videos",
            titleEn = "ICT With Mahesh Videos",
            titleSi = "YouTube වීඩියෝ පාඩම් (@MaheshKodituwakku)",
            subtitleEn = "Full video tutorials, past paper discussions & practical walkthroughs",
            subtitleSi = "මහේෂ් කොඩිතුවක්කු මහතාගේ වීඩියෝ පාඩම් සහ ප්‍රශ්න පත්‍ර සාකච්ඡා",
            url = YOUTUBE_URL,
            pageSlug = "@MaheshKodituwakku",
            section = CurriculumSection.VIDEOS,
            kind = ResourceKind.VIDEO,
            examLevel = "ALL",
            searchKeywords = listOf("video", "youtube", "mahesh", "channel", "වීඩියෝ"),
        ),
    )

    val gradeSections: List<CurriculumSection> = listOf(
        CurriculumSection.GRADE_10,
        CurriculumSection.GRADE_11,
        CurriculumSection.GRADE_12,
        CurriculumSection.GRADE_13,
    )

    val gradeLessonResources: List<IctResource> = allResources.filter { it.section.isGradeSection }

    val examAndPracticeResources: List<IctResource> = allResources.filter {
        it.section == CurriculumSection.MCQ ||
            it.kind == ResourceKind.QUIZ ||
            it.kind == ResourceKind.GAME
    }

    val pythonCertificateResource: IctResource = allResources.first { it.id == "portal_python_cert" }

    val youtubeChannelResource: IctResource = allResources.first { it.id == "portal_youtube_videos" }

    fun findById(id: String): IctResource? = allResources.find { it.id == id }

    fun countForSection(section: CurriculumSection): Int =
        allResources.count { it.section == section }
}
