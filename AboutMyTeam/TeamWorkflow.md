# Team & Git Workflow

## ผู้พัฒนา (Solo Multi-Branch Workflow)
- พุฒิเมธ สังวรราชทรัพย์ 673380417-1 — รับผิดชอบทุกโมดูลโดยแยกพัฒนาตาม Feature Branch

## กระบวนการทำงาน (TDD + Feature Branching)
1. แตก Branch ใหม่จาก `main` ในรูปแบบ `Putthimed_4171-feature`
2. เขียน Unit Test (JUnit) ให้ล้มเหลวก่อน (Red) แล้ว Commit
3. เขียนโค้ดให้ผ่าน Test (Green) และปรับปรุงโค้ด (Refactor) แล้ว Commit
4. Push ขึ้น GitHub และเปิด Pull Request เพื่อตรวจสอบและ Merge เข้า `main`

```mermaid
gitGraph
   commit id: "Created TeamWorkflow.md"
   branch Putthimed_4171-core
   checkout Putthimed_4171-core
   commit id: "Test: normal numbers"
   commit id: "Feat: core FizzBuzz"
   checkout main
   merge Putthimed_4171-core
   branch Putthimed_4171-fizz
   checkout Putthimed_4171-fizz
   commit id: "Test: Fizz (div by 3)"
   commit id: "Feat: Fizz logic"
   checkout main
   merge Putthimed_4171-fizz
   branch Putthimed_4171-buzz
   checkout Putthimed_4171-buzz
   commit id: "Test: Buzz (div by 5)"
   commit id: "Feat: Buzz logic"
   checkout main
   merge Putthimed_4171-buzz
   branch Putthimed_4171-fizzbuzz
   checkout Putthimed_4171-fizzbuzz
   commit id: "Test: FizzBuzz (div by 3 & 5)"
   commit id: "Feat: FizzBuzz logic"
   checkout main
   merge Putthimed_4171-fizzbuzz
```
