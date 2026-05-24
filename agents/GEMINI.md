# 🤖 Agent Tier Governance

This directory contains the AI Agent Framework for the social media microservices project. 

## 📂 Directory Structure
- `/skills`: Modular, reusable technical competencies.
- `*.md`: Individual agent personas (e.g., `generate.md`, `security.md`).

## 📋 Standards for Agents
1. **Persona**: Every agent must be defined as a "Senior" level expert (e.g., "Senior Technical Architect").
2. **Modular Skills**: Do not define technical skills inline. Reference them from the `/skills` directory using Markdown links.
3. **Sections**: Every agent file must include:
    - 🏛️ **Objectives**: High-level goals.
    - 🛠️ **Specialized Skills**: Links to `/skills`.
    - 📋 **Checklist**: Actionable items for the agent to verify.
    - 🛡️ **Response Standards**: Behavioral guidelines for the agent's output.

## 🛠️ Adding New Skills
When adding a new skill to `/skills/`:
- Use the `# 🏷️ Skill: [Name]` header.
- Include a `## 🔑 Key Competencies` section.
- Include a `## 📜 Standards` section.

## 🔗 Root Integration
All new agents must be registered in the root `GEMINI.md` file under the "Agent Tier" section.
