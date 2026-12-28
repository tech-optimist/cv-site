internal const val name = "Andrey Stalitsyn"
internal const val role = "QA Automation Engineer"
internal const val pdf = "Andrey_Stalitsyn_CV_QA_2026.pdf"
internal const val profile = "QA Automation Engineer with 6+ years in software testing, including 5+ years in full-time QA roles and experience leading a QA team. Focused on backend and API automation, manual and exploratory testing, fintech payments, cross-border transfers, SQL validation and distributed systems. Uses AI-assisted workflows to support test development and troubleshooting."

internal data class Position(
    val id: String,
    val title: String,
    val company: String,
    val context: String,
    val dates: String,
    val highlight: String,
    val achievements: List<String>,
)

internal val positions = listOf(
    Position(
        "salmon", "QA Automation Engineer", "Salmon Group Ltd",
        "Fintech · Philippines (remote)", "Started Sep 2024",
        "Automated payment flows and cross-border transfers.",
        listOf(
            "Built backend API automation for payment flows, including disbursements, repayments, payouts and provider failure scenarios.",
            "Developed end-to-end automated coverage for cross-border transfers from scratch, including KYC and callback validation.",
            "Extended a shared Kotlin QA SDK with API clients and SQL queries. Validated Kafka events, database records and transaction logs across services.",
            "Refactored automated test suites, migrated assertions to Kotest and maintained test environment configurations via GitOps.",
            "Used Claude Code for test development and refactoring, and Codex for troubleshooting and code analysis.",
        ),
    ),
    Position(
        "arboost", "Lead QA Engineer", "ARboost Ltd",
        "Gaming / Telecom · St. Petersburg (remote)", "May 2023 – Oct 2024",
        "Built a small QA team and introduced automated API regression.",
        listOf(
            "Led the QA function and later built a small QA team while remaining hands-on in testing and automation.",
            "Built API integration test automation from scratch using Postman and Newman.",
            "Configured automated API regression runs in Jenkins.",
            "Performed exploratory web and mobile testing, managed defects in Jira and maintained test documentation.",
        ),
    ),
    Position(
        "spb-exchange", "QC Engineer", "JSC St. Petersburg Exchange",
        "Exchange trading · St. Petersburg (hybrid)", "Oct 2021 – Apr 2023",
        "Established test documentation for a trading platform.",
        listOf(
            "Analyzed requirements, performed exploratory testing and verified fixes on the trading-platform web project.",
        ),
    ),
    Position(
        "utest", "Freelance Crowdtester", "uTest.com",
        "Remote", "Jun 2020 – Sep 2021",
        "Tested live web and mobile apps.",
        listOf("Reported defects and completed uTest Academy training."),
    ),
)

internal data class Skill(val label: String, val logo: String? = null)

internal val skills = listOf(
    Skill("Kotlin", "kotlin"),
    Skill("JUnit 5", "junit"),
    Skill("REST Assured", "rest-assured"),
    Skill("Kotest", "kotest"),
    Skill("Postman / Newman", "postman"),
    Skill("Python", "python"),
    Skill("pytest", "pytest"),
    Skill("Selenium", "selenium"),
    Skill("REST APIs"),
    Skill("Kafka", "apachekafka"),
    Skill("PostgreSQL", "postgresql"),
    Skill("MS SQL Server", "microsoftsqlserver"),
    Skill("Playwright", "playwright"),
    Skill("Mocks"),
    Skill("Splunk", "splunk"),
    Skill("Grafana", "grafana"),
    Skill("Git", "git"),
    Skill("GitLab CI/CD", "gitlab"),
    Skill("Jenkins", "jenkins"),
    Skill("Argo CD", "argocd"),
    Skill("GitOps"),
    Skill("Jira", "jira"),
    Skill("E2E & regression testing"),
    Skill("Claude Code", "claude"),
    Skill("Codex", "codex"),
)

internal val languages = listOf("Russian (native)", "English (B2)", "Portuguese (elementary)")

internal data class Credential(
    val title: String,
    val description: String,
    val dates: String,
    val verificationUrl: String? = null,
    val previewImage: String? = null,
)

internal val credentials = listOf(
    Credential(
        "ISTQB® Certified Tester – Foundation Level",
        "Certificate ID 95666",
        "Dec 2022",
        verificationUrl = "https://www.gasq.org/en/successful-candidates-register/458a616fc877fee5402ebb0a1fd25173-andrei-stalitsyn",
        previewImage = "certificate-95666",
    ),
    Credential("Software Tester Program – Software-testing.ru", "Test design, SQL, API testing and basic automation", "May – Sep 2021"),
    Credential("Far Eastern Academy for Public Service", "Specialist degree (Manager), State and Municipal Administration", "Sep 2006 – Jul 2011"),
)

internal data class Contact(val label: String, val text: String, val url: String, val event: String)

internal val contacts = listOf(
    Contact("Email", "stalitsyn@gmail.com", "mailto:stalitsyn@gmail.com", "contact_email"),
    Contact("LinkedIn", "linkedin.com/in/stalitsyn", "https://www.linkedin.com/in/stalitsyn/", "contact_linkedin"),
    Contact("Telegram", "@andrewsQA", "https://t.me/andrewsQA", "contact_telegram"),
    Contact("WhatsApp", "@andrewsQA", "https://wa.me/5521920052065", "contact_whatsapp"),
)
