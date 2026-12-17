# Andrey Stalitsyn · QA Automation Engineer

I build Kotlin tests for backend systems. When I test a payment or a cross-border transfer, I might follow a Kafka event, check the database record and read the transaction logs across services. Before working on fintech payments, I led a small QA team and set up automated API regression runs.

I built this résumé in Kotlin, the same language I use for automation at work. You can skim the roles and open any one for the details, or [download the PDF résumé](site/Andrey_Stalitsyn_CV_QA_2026.pdf).

### A green test run

The demo test run covers transfer callbacks, payment failures and API regression in GitLab CI. One of the checks, `shouldProcessPaymentsOnTheClientsMachine()`, comes with a familiar exchange.

> “It works on my machine.”
>
> “We can’t ship your machine to the customer.”
