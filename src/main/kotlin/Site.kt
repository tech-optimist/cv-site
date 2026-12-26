import java.net.URI
import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.writeText

private data class DemoCase(val label: String, val name: String, val explanationHtml: String)

private val demoCases = listOf(
    DemoCase(
        "UI regression",
        "shouldProcessPaymentsOnTheClientsMachine()",
        "A payment fails in the test environment.<br><strong>Developer:</strong> It works on my machine.<br><strong>QA:</strong> We can’t ship your machine to the customer.",
    ),
    DemoCase(
        "API regression",
        "shouldRunApiRegressionInGitLab()",
        "All green. Did any tests run?",
    ),
    DemoCase(
        "Backend regression",
        "shouldCallBackBeforeIFileTheBug()",
        "I was one click away from reporting a bug in Jira when the transfer callback arrived.",
    ),
)

private fun String.html() = replace("&", "&amp;")
    .replace("<", "&lt;")
    .replace(">", "&gt;")
    .replace("\"", "&quot;")
    .replace("'", "&#39;")

fun main(args: Array<String>) {
    val (destination, websiteId, scriptUrl) = args
    require(websiteId.isBlank() == scriptUrl.isBlank()) {
        "Set both UMAMI_WEBSITE_ID and UMAMI_SCRIPT_URL to enable analytics."
    }
    val analytics = if (websiteId.isBlank()) {
        ""
    } else {
        val script = URI(scriptUrl)
        require(script.scheme == "https" && script.host != null) { "Umami requires an HTTPS script URL." }
        """<script defer src="${scriptUrl.html()}" data-website-id="${websiteId.html()}"></script>"""
    }
    Path.of(destination).createDirectories().resolve("index.html").writeText(page(analytics))
}

private fun page(analytics: String) = """
    <!doctype html>
    <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <meta name="description" content="Andrey Stalitsyn, QA Automation Engineer specializing in backend and API testing, Kotlin, and fintech payments.">
      <title>$name | $role</title>
      <link rel="icon" type="image/x-icon" href="favicon.ico">
      <link rel="stylesheet" href="styles.css">
      $analytics
      <script defer src="site.js"></script>
    </head>
    <body>
      <a class="skip-link" href="#content">Skip to content</a>
      <header class="site-header">
        <div class="frame topbar">
          <a class="wordmark" href="#content">Andrey Stalitsyn</a>
          <nav aria-label="Main navigation">
            <a href="#experience">Experience</a>
            <a href="#skills">Skills</a>
            <a href="#contact">Contact</a>
          </nav>
        </div>
        <progress class="scroll-progress" aria-label="Page scroll progress" max="1" value="0" hidden></progress>
      </header>
      <main id="content" class="frame">
        <section class="hero" aria-labelledby="name">
          <div class="hero-copy">
            <p class="role">QA Automation Engineer <span>·</span> Backend &amp; API</p>
            <h1 id="name" aria-label="${name.html()}">
              <button class="name-replay name-animated" type="button" aria-label="Replay name animation" disabled>${animatedName()}</button>
            </h1>
            <p class="intro">${profile.html()}</p>
            <a class="download" href="$pdf" download data-umami-event="download_cv">Download CV <span>PDF ↓</span></a>
          </div>
          <aside class="profile" aria-label="Profile details">
            <dl>
              <dt>Based in</dt><dd>Rio de Janeiro, Brazil</dd>
              <dt>Mobility</dt><dd>Open to relocation</dd>
              <dt>Certification</dt><dd>ISTQB® CTFL</dd>
              <dt>Also open to</dt><dd>AI Automation Engineer and AI-enabled Engineering Manager roles</dd>
            </dl>
          </aside>
        </section>

        <section id="experience" class="section" aria-labelledby="experience-title">
          <div class="section-heading">
            <h2 id="experience-title">Experience</h2>
            <button class="text-button" id="toggle-positions" type="button" hidden>Expand all</button>
          </div>
          <div class="timeline">
            ${positions.joinToString("\n") { positionCard(it) }}
          </div>
        </section>

        <section id="skills" class="section" aria-labelledby="skills-title">
          <div class="section-heading">
            <h2 id="skills-title">Skills</h2>
            <button class="text-button" id="toggle-skills-motion" type="button" hidden>Pause motion</button>
          </div>
          <ul class="skill-cloud" id="skill-cloud" role="list" aria-label="Technical skills">
            ${skills.mapIndexed { index, skill -> skillTag(skill, index) }.joinToString("\n")}
          </ul>
          <div class="skill-languages">
            <h3>Languages</h3>
            <ul role="list">
              ${languages.joinToString("\n") { "<li>${it.html()}</li>" }}
            </ul>
          </div>
        </section>

        <section class="section" aria-labelledby="credentials-title">
          <h2 id="credentials-title">Education &amp; certification</h2>
          <ul class="credentials">
            ${credentials.joinToString("\n") {
                val description = it.description.html()
                val descriptionHtml = it.verificationUrl?.let { url ->
                    """<a href="${url.html()}">$description</a>"""
                } ?: description
                val preview = it.previewImage?.html()?.let { image ->
                    """
                    <button class="credential-preview" type="button" aria-label="View $description" aria-haspopup="dialog">
                      <img src="$image-thumb.webp" alt="" loading="lazy">
                    </button>
                    <dialog class="certificate-viewer" aria-label="$description">
                      <form method="dialog"><button type="submit" autofocus>Close</button></form>
                      <img src="$image.webp" alt="$description" loading="lazy">
                    </dialog>
                    """
                }.orEmpty()
                """<li><div><strong>${it.title.html()}</strong><div class="credential-description"><p>$descriptionHtml</p>$preview</div></div><span class="date">${it.dates.html()}</span></li>"""
            }}
          </ul>
        </section>

        <section id="test-run" class="section" aria-labelledby="test-run-title">
          <div class="demo">
            <div class="demo-header">
              <h2 id="test-run-title">Test Run</h2>
              <p class="run-status" role="status">Passed <span id="passed-count">0</span> · Failed 0</p>
              <button class="run-button" id="run-tests" type="button" hidden>Run</button>
            </div>
            <ul class="demo-results">
                ${demoCases.joinToString("\n") { check ->
                    """
                    <li class="demo-result" data-state="pending">
                      <span class="result-indicator" aria-hidden="true"></span>
                      <span>${check.label.html()}<small class="result-state">Pending</small></span>
                    </li>
                    """.trimIndent()
                }}
            </ul>
            <details class="demo-details">
              <summary>Test details <span class="expand-mark" aria-hidden="true"></span></summary>
              <div class="demo-cases">
                ${demoCases.joinToString("\n") { demoCheck(it) }}
              </div>
            </details>
          </div>
        </section>

        <aside id="octopus" class="section" aria-label="Quote">
          <div class="octopus-note" data-spoiler="closed">
            <div id="octopus-content" class="octopus-content">
              <blockquote class="octopus-quote" tabindex="-1">
                <p>“Becoming <em>octopus-shaped</em>”</p>
              </blockquote>
              <button class="octopus-button" type="button" aria-label="Tickle the octopus" disabled>
                <span class="octopus" aria-hidden="true">
                  ${List(8) { """<span class="octopus-arm" style="--arm-index: $it"></span>""" }.joinToString("\n")}
                  <span class="octopus-body">
                    <span class="octopus-eye"></span><span class="octopus-eye"></span>
                    <span class="octopus-cheek"></span><span class="octopus-cheek"></span>
                    <span class="octopus-smile"></span>
                  </span>
                </span>
              </button>
            </div>
            <button class="octopus-spoiler" type="button" aria-label="Reveal quote" aria-controls="octopus-content" hidden></button>
          </div>
        </aside>

        <section id="contact" class="section contact" aria-labelledby="contact-title">
          <h2 id="contact-title">Contact</h2>
          <dl>
            ${contacts.joinToString("\n") { contactRow(it) }}
          </dl>
        </section>
      </main>
    </body>
    </html>
""".trimIndent() + "\n"

private fun animatedName(): String {
    val (firstName, lastName) = name.split(' ', limit = 2)
    return nameLine(firstName, 0) + nameLine("$lastName.", firstName.length)
}

private fun nameLine(text: String, startIndex: Int): String {
    val letters = text.mapIndexed { index, letter ->
        val styleClass = if (letter == '.') "name-letter name-period" else "name-letter"
        """<span class="$styleClass" style="--letter-index: ${startIndex + index}">${letter.toString().html()}</span>"""
    }.joinToString("")
    return """<span class="name-line" aria-hidden="true">$letters</span>"""
}

private fun skillTag(skill: Skill, index: Int): String {
    val icon = skill.logo?.let {
        """<img src="skills/${it.html()}.png" alt="" width="22" height="22" loading="lazy">"""
    }.orEmpty()
    return """<li class="skill-tag" style="--skill-index: $index">$icon<span>${skill.label.html()}</span></li>"""
}

private fun positionCard(position: Position) = """
    <details class="position" data-position="${position.id.html()}">
      <summary>
        <span class="position-title">
          <strong>${position.title.html()}</strong>
          <span class="company">${position.company.html()}</span>
          <span class="highlight">${position.highlight.html()}</span>
        </span>
        <span class="date">${position.dates.html()}</span>
        <span class="expand-mark" aria-hidden="true"></span>
      </summary>
      <div class="position-body">
        <p class="context">${position.context.html()}</p>
        <ul>
          ${position.achievements.joinToString("\n") { "<li>${it.html()}</li>" }}
        </ul>
      </div>
    </details>
""".trimIndent()

private fun demoCheck(check: DemoCase) = """
    <details class="demo-case" data-test="${check.name.html()}">
      <summary><code>${check.name.html()}</code><span class="expand-mark" aria-hidden="true"></span></summary>
      <p>${check.explanationHtml}</p>
    </details>
""".trimIndent()

private fun contactRow(contact: Contact) = """
    <div>
      <dt>${contact.label.html()}</dt>
      <dd><a href="${contact.url.html()}" data-umami-event="${contact.event.html()}">${contact.text.html()}</a></dd>
    </div>
""".trimIndent()
