# 6-month DSA interview plan

Dec 14, 2026 · @Someone

## Summary

You start applying in June 2027, after 24 weeks of about 10 to 12 hours a week, with roughly 220 solved problems and 10+ mock interviews behind you.

- **Where you are now:** you know the theory (Grokking twice, NeetCode basics up to Merge Sort) but practice has gone cold. The gap is pattern recognition under time pressure, not knowledge.
- **Backbone:** the NeetCode 150 list, since you already pay for NeetCode. Watch the lesson, then solve the list problems for that topic. Add LeetCode extras only where a topic feels weak.
- **Shape of the plan:** months 1 to 3 rebuild every core pattern, month 4 covers the hard topics (DP, advanced graphs), months 5 and 6 switch to timed mixed practice, mock interviews, system design basics and behavioral prep.
- **Rule that matters most:** a problem counts as learned only when you can re-solve it from scratch a week later without hints.

## Language: Java

Use Java for every problem in this plan. It is accepted at Amazon, Noon and Odoo, and its strict types catch many bugs before you run the code.

- **Trade-off to know:** Java is wordier than Python, so practice typing common setups (maps, queues, comparators) until they are automatic. That speed comes in Week 1 and the first month.
- **Odoo note:** Odoo's product is built in Python. Solving in Java is fine for their coding rounds as far as candidate reports show, but expect to use Python on the job there.

### Week 1 syntax recap (about 6 hours)

Learn only what problem solving needs, not the whole language.

1. Arrays and `ArrayList`, `Arrays.sort`, `Arrays.fill`, sorting with a lambda comparator `(a, b) -> a[0] - b[0]`
2. `String`, `StringBuilder`, `charAt`, `toCharArray`, `c - 'a'` for letter counts, why `+` in a loop is slow
3. `HashMap` (`getOrDefault`, `merge`, `entrySet`), `HashSet`
4. `ArrayDeque` as both stack (`push`/`pop`) and queue (`offer`/`poll`); never use the old `Stack` class
5. `PriorityQueue` with a comparator (min-heap by default; `Collections.reverseOrder()` for max), `TreeMap` with `floorKey`/`ceilingKey`
6. `ListNode` and `TreeNode` classes, recursion, memoization with an `int[]` or `HashMap`
7. Pitfalls: `int` overflow (use `long`), `Integer.MAX_VALUE`, comparing `Integer` objects with `==` (use `.equals`)

Solve 10 Easy problems (NeetCode 150 Arrays & Hashing Easies plus a few from LeetCode) using only these tools to lock the syntax in.

## Weekly routine

Five short weekday sessions plus one longer weekend block, about 10 to 12 hours a week, fit around a full-time job.

| Day | Time | What |
| --- | --- | --- |
| Sun to Wed | 1.5 h each | Watch the topic lesson, then solve 2 new problems |
| Thu | 1 h | Re-solve 3 problems from 7 days ago, from scratch |
| Fri or Sat | 3 h | 1 timed mixed set (2 problems in 45 min), review mistakes, catch up |
| One day | Rest | No problems. Rest is part of the plan |

### How to work a problem

1. Read it, restate it, write 2 small examples and 1 edge case by hand.
2. Say the brute force and its Big-O out loud before anything else.
3. Look for the pattern (two pointers, sliding window, BFS, and so on). Give yourself **25 minutes** stuck time on a Medium.
4. Still stuck? Read only the hint or the first 2 minutes of the NeetCode video, then try again.
5. After solving or reading the answer, write a 3-line note: the pattern, the key idea, the mistake you made.
6. Mark it for re-solve in 7 days. If you fail the re-solve, mark it again for 7 days later.

### Habits that build real problem-solving skill

- **Talk out loud** while you solve, even alone. Interviewers grade your thinking, not just the code.
- **Code without autocomplete** (LeetCode editor or a plain text file) from month 3 on.
- **Track everything** in one sheet: problem, pattern, date, solved alone (yes/no), re-solve date.

## Month-by-month roadmap

You finish all 150 NeetCode problems by the end of month 4, then spend months 5 and 6 on speed, mocks and the non-coding rounds. Counts are NeetCode 150 problems plus about 70 extras from LeetCode.

| Weeks | Topics | NeetCode 150 | Extras | Goal for the block |
| --- | --- | --- | --- | --- |
| 1 | Python recap, Big-O refresh | 0 | 10 Easy | Write any basic data structure in Python without looking it up |
| 2 to 3 | Arrays & Hashing, Two Pointers | 14 | 6 | Spot when a hash map turns O(n^2) into O(n) |
| 4 | Sliding Window, Stack | 13 | 3 | Know fixed vs. variable windows, monotonic stack |
| 5 | Binary Search | 7 | 4 | Binary search on the answer, not just on arrays |
| 6 | Linked List | 11 | 2 | Fast/slow pointers, reverse in place, dummy node |
| 7 to 8 | Trees (DFS, BFS, BST) | 15 | 6 | Write recursive and iterative traversals cold |
| 9 | Heap / Priority Queue, Tries | 10 | 3 | Top-k and merge-k patterns |
| 10 | Backtracking | 9 | 3 | One template for subsets, permutations, combinations |
| 11 to 12 | Graphs (BFS/DFS on grids, topological sort, Union-Find) | 13 | 6 | Turn a word problem into a graph |
| 13 to 14 | 1-D and 2-D Dynamic Programming | 23 | 6 | Recursion, then memo, then table, every time |
| 15 | Greedy, Intervals | 14 | 3 | Sort first, then decide |
| 16 | Advanced Graphs (Dijkstra, MST), Bit Manipulation, Math | 21 | 0 | Recognize them; depth here matters least |
| 17 to 20 | Mixed timed sets, Amazon-tagged problems, weekly LeetCode contests, system design basics | re-solves | 20 | 2 Mediums in 45 min, talking out loud |
| 21 to 24 | Mock interviews, behavioral stories, data modelling and OOP design, applications | re-solves | 10 | Ready for real loops |

**Total:** 150 NeetCode plus about 80 extras, roughly 230 problems. Mix is about 30% Easy, 60% Medium, 10% Hard.

### Months 5 and 6 in detail

- **Mock interviews:** start in week 17 with 1 a week, then 2 a week from week 21. Use a friend, a free peer mock site, or ask me to run one in this project.
- **System design basics** (weeks 17 to 20, about 2 h a week): load balancers, caching, databases and indexes, queues, and 4 classic designs (URL shortener, rate limiter, chat, news feed). Your Laravel backend work gives you a head start here.
- **Data modelling and OOP design** (weeks 21 to 22): design schemas and classes for small business systems like inventory, invoicing or a library. Odoo tests this directly.
- **Behavioral** (weeks 21 to 24): write 8 to 10 STAR stories from your real work, each with a number in it, and map them to Amazon's Leadership Principles.
- **Applications:** update your CV in week 20 and send the first applications in week 22, to companies you care about least first, as practice.

## Target companies and their interviews

All three test problem solving first. Amazon adds system design and behavioral rounds; Odoo adds data modelling.

| Company | Process (from official page or candidate reports) | What to emphasize |
| --- | --- | --- |
| [Amazon](https://atoz.amazon/en-us/jobs/hiring-process/interview-prep/software-development-engineer-ii) | Online assessment: 2 coding questions in 90 min, a short systems design part, a work-style survey. Then 4 interviews of 55 min: coding, at least 1 system design, and 2 to 3 behavioral questions each on the Leadership Principles | Clean, tested code with edge cases; no IDE; STAR stories with numbers |
| [Noon](https://www.glassdoor.co.uk/Interview/noon-Software-Engineer-Interview-Questions-EI_IE1669856.0,4_KO5,22.htm) (Cairo) | HR call in English, an assessment, then 2 technical rounds, 1 culture fit, 1 bar raiser. Candidates call it challenging; about 2 months end to end | Problem solving, clear communication in English |
| Odoo ([Egypt](https://www.jointaro.com/interviews/companies/odoo/experiences/software-engineer-egypt-june-1-2025-no-offer-positive-f12b896b/), [Dubai](https://leetcode.com/discuss/post/8539138/odoo-dubai-interview-experience-software-xy1z/)) | Coderbyte online test (a Medium, sometimes logic puzzles), HR call, then one 3-hour technical: Easy plus Medium coding, a small system design (e.g. inventory with FIFO costing) and database/data modelling | Easy and Medium speed, schema design with keys and relations |

- **Pay currency:** check it per role before you apply. Local offices in Cairo may pay in EGP even at global companies; remote roles and Gulf or EU offices are where USD or EUR pay is most common.
- **Other companies that fit the same prep:** any remote-first company hiring in Egypt that runs LeetCode-style rounds. The plan covers them without changes.

## Milestones and checkpoints

Three gates tell you whether to move on or spend one more week on weak topics.

&#91;embedded content: 6-month roadmap · 4 phases, 3 gates\]

- **Gate 1, Feb 7:** pick 10 random problems from weeks 2 to 8. Pass if you solve 8 alone, under 25 minutes each.
- **Gate 2, Apr 4:** all 150 NeetCode problems done. Pass if you solve 2 unseen Mediums in 45 minutes total.
- **Gate 3, May 2:** pass 2 mock interviews in a row: solve, explain your approach and test your code out loud.
- **If a gate fails:** add 1 week on your 2 weakest topics, then retest. Do not restart the plan.

### Tracking

- One spreadsheet: problem, topic, difficulty, date, solved alone (yes/no), re-solve date, 3-line note.
- Join the LeetCode weekly contest from week 17. A steady contest rating is a good outside check on speed.
- Check in weekly here: tell me what you solved and where you got stuck, and I'll adjust the next week.

## Sources

- [Amazon SDE interview prep (official)](https://atoz.amazon/en-us/jobs/hiring-process/interview-prep/software-development-engineer-ii)
- [Noon software engineer interview reports, Glassdoor](https://www.glassdoor.co.uk/Interview/noon-Software-Engineer-Interview-Questions-EI_IE1669856.0,4_KO5,22.htm)
- [Odoo Egypt interview experience, Taro](https://www.jointaro.com/interviews/companies/odoo/experiences/software-engineer-egypt-june-1-2025-no-offer-positive-f12b896b/)
- [Odoo Dubai interview experience, LeetCode Discuss](https://leetcode.com/discuss/post/8539138/odoo-dubai-interview-experience-software-xy1z/)
