# TTTK1143 – Tutorial 6: Stack (Section B)

This repository contains five Java programs for Section B of Tutorial 6.

## Files

| Question | Java file | Purpose |
|---|---|---|
| 17 | `InfixPostfixConverter.java` | Converts an infix expression into Reverse Polish Notation (postfix). |
| 18 | `PostfixMachine.java` | Evaluates a postfix expression that ends with `;`. |
| 19 | `BalanceSymbolChecker.java` | Checks whether brackets are balanced and correctly ordered. |
| 20 | `BalanceHTMLTags.java` | Checks matching `<p>`, `<b>`, `<i>` and `<u>` HTML tags. |
| 21 | `UndoEditor.java` | Implements text entry and undo history using two stacks. |

## Requirements

- Java JDK 8 or later.
- A terminal, Command Prompt, or an IDE such as IntelliJ IDEA, Eclipse, or NetBeans.

## Compile

Open a terminal in this folder and run:

```bash
javac *.java
```

## Run each program

```bash
java InfixPostfixConverter
java PostfixMachine
java BalanceSymbolChecker
java BalanceHTMLTags
java UndoEditor
```

Run one program at a time. Each program has its own `main` method.

## Sample tests from Tutorial 6

### Q17 – Infix to Postfix

Input:

```text
3 + 4 * 5
```

Output:

```text
3 4 5 * +
```

### Q18 – Postfix Machine

Input:

```text
4 2 3 * + ;
```

Output:

```text
10
```

Another test:

```text
120 3 4 * - 5 + ;
```

Output:

```text
113
```

### Q19 – Balance Symbol Checker

Input:

```text
( 4 + ( 2 * 3 ) ) ;
```

Output:

```text
Balance
```

### Q20 – Balance HTML Tags

Input:

```html
<p> you are the <i> semicolon </i> to <b> my </b> statement </p>
```

Output:

```text
Balance
```

### Q21 – My Undo Editor

Enter one word per line and finish with `EXIT`. Enter `UNDO` to remove the most recent word.

## Notes

- The programs use Java's `Stack` class to follow the stack-based requirements in Tutorial 6.
- Postfix division uses integer division, as required by the integer output in the tutorial.
- Q19 checks `()`, `[]`, and `{}`; other characters are ignored.
- Q21 displays the undo history in the order that words were removed.

## Upload to GitHub

1. Sign in to GitHub and create a new repository, for example `TTTK1143-Tutorial6-Stack`.
2. Keep the repository public or private according to your lecturer's instructions.
3. Do not add another README during repository creation because this project already includes one.
4. Extract this ZIP file on your computer.
5. Open the new GitHub repository, choose **Add file → Upload files**, and upload the five `.java` files, `README.md`, and `.gitignore` from the extracted folder.
6. Enter a commit message such as `Add Tutorial 6 Section B Java programs`, then select **Commit changes**.

Alternatively, open a terminal inside the extracted project folder and use:

```bash
git init
git add .
git commit -m "Add Tutorial 6 Section B Java programs"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TTTK1143-Tutorial6-Stack.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username and use the repository URL shown by GitHub.

## Q21 sample note

The sample input's undo commands remove `Today`, `show`, `simulation`, and `that` in that order. The program therefore lists the undo history as `Today show simulation that` (chronological removal order). The PDF sample output lists `Today show that simulation`, which appears inconsistent with its own sample input sequence.
