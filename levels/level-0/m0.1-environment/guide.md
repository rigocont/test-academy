# M0.1 Work environment (6 h)

## Objective

Get your computer ready for the whole course and understand what each tool is for.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | What we will build in the academy and why TypeScript + Playwright |
| 30 min | Guided installation: Node.js LTS, Git, VS Code |
| 30 min | The terminal: moving between folders and running commands |
| 15 min | Clone this repo, `npm install` and run the first tests |

## Key concepts

| Tool | What it is for |
|---|---|
| **Node.js** | Runs JavaScript and TypeScript outside the browser. Playwright runs on Node. |
| **npm** | Installs libraries (like Playwright) and runs the scripts in `package.json`. |
| **npx** | Runs a tool installed in the project: `npx playwright test`. |
| **TypeScript** | JavaScript with types. It warns you about errors before you run the test. |
| **VS Code** | Editor. Install the official **Playwright Test for VS Code** extension. |

Terminal commands you will use throughout the course:

```bash
pwd                 # which folder am I in?
ls                  # what is in here? (also works in Windows PowerShell)
cd levels/level-0   # go into a folder
cd ..               # go up one folder
node --version      # is Node installed?
```

## Lab (4 h)

1. Install Node.js LTS (version 20 or later), Git and VS Code.
2. Clone the repo and go into the folder:

   ```bash
   git clone https://github.com/rigocont/test-academy.git
   cd test-academy
   npm install
   npx playwright install chromium
   ```

3. Run the Level 0 tests. It is normal for almost all of them to fail: you have not done the exercises yet.

   ```bash
   npm run test:level0
   ```

4. Start the practice store and open it in the browser at `http://localhost:3000`:

   ```bash
   npm run app
   ```

5. Log in with the user `standard` and the password `secret123`. Go through every page.
6. Create a file `hello.ts` with `console.log('Hello, QA')` and run it with `npx tsx hello.ts`.

**Done when:** the tests run (even if they fail), the store opens and `hello.ts` prints the message.

## Review questions

1. What is the difference between `npm` and `npx`?
2. Why TypeScript and not plain JavaScript?
3. What does `npm install` do with the `package.json` file?

## For the instructor

- The most common mistake is installing an old Node. Ask for `node --version` during the session.
- On Windows, recommend the VS Code integrated terminal to avoid path problems.
