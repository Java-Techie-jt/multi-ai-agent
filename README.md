# multi-ai-agent

This is a local, read-only support demo. Use synthetic data only. It looks up
order status and refund eligibility; it does not cancel orders or issue refunds.
It binds to loopback by default. Do not expose it to other users or networks
without authentication and per-order authorization; loopback is not an identity
or authorization check. Set `DB_USERNAME` and `DB_PASSWORD` for your local
MySQL instance rather than storing credentials in the repository.

<img width="1672" height="941" alt="Modern AI Agent Architecture Flowchart" src="https://github.com/user-attachments/assets/b600f1a5-3b27-4e5b-b427-e5ff60656526" />


<img width="1672" height="941" alt="LangChain4j Multi-Agent Workflow Diagram" src="https://github.com/user-attachments/assets/76d4aa68-e004-4ff0-b5e0-963300e33f54" />
