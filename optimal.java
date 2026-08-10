class Solution {
    public List<String> fizzBuzz(int n) {


        List<String> answer = new ArrayList<>();

        for(int i =1;i<=n;i++){

            if(i%3==0 &&i%5==0){

                answer.add("FizzBuzz");

            }

            else if(i%5==0){

                answer.add("Buzz");
            }

            else if(i%3==0){

                answer.add("Fizz");
            }
            else{

               answer.add(String.valueOf(i));
            }
        }

        return answer;

        
        
    }
}

*/🧠 FizzBuzz — Quick Notes
📌 Core Logic

For numbers 1 to n:

Condition	Output
Divisible by 3 and 5	"FizzBuzz"
Divisible by 3	"Fizz"
Divisible by 5	"Buzz"
Otherwise	Number
⚠️ Condition Order

Always check both first.

3 & 5 → FizzBuzz
3     → Fizz
5     → Buzz
else  → number

Why?

15 is divisible by both 3 and 5.
If we check i % 3 == 0 first, 15 will become "Fizz".

📌 1-Based Loop

FizzBuzz starts from 1, not 0:

for(int i = 1; i <= n; i++)
📌 Return Type

Since multiple strings are returned:

List<String> answer = new ArrayList<>();

Add each result:

answer.add("Fizz");

Finally:

return answer;
📌 int → String

Don't do:

(String)i ❌

Use:

String.valueOf(i) ✅
⏱️ Complexity

Time: O(n)
Space: O(n) — output list. */
