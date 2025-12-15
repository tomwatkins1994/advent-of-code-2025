# Advent of Code 2025

## Day 01

* **Part 1** - Simple enough
* **Part 2** - The change to the requirements in lead to me contemplating the functional approach I had in part 1.
    * The edge case where the dial starting on 0 before rotating caught me out more than I care to admit
    * The `getNumZeroes()` function returning both the number of zeroes but also the new position felt a bit dirty but
      worked ok
    * I decided to do an OOP Refactor once I had the correct answer to see if the code felt nicer. I do think it did as
      I could keep track of the current position and number of zeroes in the state for the `Safe` class
    * I also think that because I no longer had to test the number of zeroes being returned (I am just telling my class
      to turn the dial now) it felt less like I was testing implementation detail for the combination.

## Day 02

* **Part 1** - Simple enough - started with a functional approach, hoping this wouldn't bite me like it did day 1. Not
  going for `Long` over `Int` from the get-go was a surprising oversight
* **Part 2** - Tricky to get the logic adjusted but existing tests made it easy to build upon.
    * I wasn't too happy having a loop within a loop for time complexity reasons but not sure on a great
      alternative. I did manage to conditionally find a way to skip the inner loop though if I knew the length would not
      be divisible evenly by the chunk size
    * I figured there was an optimisation to reduce the outer loop iterations from the IDs length to maybe half the
      length, but I
      resisted this until I had fully passing tests
    * After getting the tests all passing and the correct answer I managed to simplify the inner loop significantly - a
      strong example of why TDD is really useful here - the R/G refactor cycle made this really easy
    * In the end, once the inner loop had been simplified it became clear that a `for` loop actually was a clearer way
      to go than a `while` loop

## Day 03

* **Part 1** - Probably the easiest 1 yet - was tempted to try and refactor some of the repeated code but seemed
  premature before seeing pt 2
* **Part 2** - Definitely the easiest part 2 so far
    * My instinct to avoid the refactor was good, I am not sure I would have ended up at the same place I ended up at by
      the end
    * Wasn't a huge amount of obvious refactoring after getting the answer due to the simplicity of the solution

## Day 04

* **Part 1** - Code produced feels ugly and repetitive but solution wasn't too difficult.
    * Identifying that corners should always be accessible early helped
    * Didn't see the need to create the diagram with the replaced rolls as this was not needed to get the answer
* **Part 2** - Solution seem fairly straightforward as soon as I read the task
    * Recursion seemed the obvious way to go, although initially I wasn't sure on how to write tests for this
    * Decided to now implement the process of replacing the rolls after using them as it felt like I would need this now
      as part of my solution
    * Realised quickly that replacing the rolls at the time of removing them would cause problems so left it to the end
      of the pass
    * Refactoring was initially changing to a `for...in` loop so I could do early returns to avoid so much nesting in
      the code
    * I also removed the repetitive code to check for `@`
    * I experimented with trying to make the list of locations a single list but this made the code needlessly complex
      just to avoid one level of nesting

## Day 05

* **Part 1** - Went for an overly complete solution and probably should have kept it somewhat simpler
    * Storing every fresh ingredient in a range in a set seemed a great idea and got tests to pass but when I ran it
      against the input I got
      OOM due to the volume of data this would add.
    * Sets seemed to be a nice way to do the lookup as looking for a value in a hash map is a efficient operation and I
      could also handle inclusive ranges with no manual logic
* **Part 2** - I decided not to remove my existing code here and just add a new method to get the new value, the way I
  had put the code together made this easy enough to do
    * Immediately had to go back to thinking that my original `Set` approach was good but need to think of how to avoid
      the OOM issues as I had before
    * `Set` was still not the right approach as I quickly identified
    * I had a lot of logic in the `getTotalFreshIngredients`, including logic to remove overlaps. Breaking out this
      logic made it much easier to test and work out issues
    * All the tests (including the acceptance test) passed but the answer was wrong, not initially sure why this is
    * It occurred to me that ranges wholly contained within another range weren't being handled - added a test case and
      getting this to pass meant my solution was now correct
    * Refactoring was mostly just using built-in Kotlin features to reduce code

## Day 06

* **Part 1** - Definitely don't feel like my solution is efficient but working ok, holding off improving until I know
  what part 2 is
* **Part 2**
    * I decided to refactor my current solution first whilst I still had passing tests as I figured this would make my
      life easier
      ~~* I quickly realised that by getting the operators first I could get the length of the columns a bit easier~~
    * ^ Was a bad assumption - trying to be too clever
    * I took for granted that the last number would be padded with spaces, so I wouldn't have to worry about out of
      range
      issues - wrong
    * Breaking every little issue into a new function with its own tests made this so much easier to work out and debug
    * Made pretty good use of the debug on this one
    * Reversing the numbers made parsing them a lot easier
    * Kotlin functional syntax made the code really nice to work with on this one

## Day 07

* **Part 1** - One of the more challenging part 1's but the most enjoyable so far for some reason
    * I nearly pivoted to OOP at one point to track the splits but tracking an intersection popped into my head just as
      I was getting into that, so I scrapped it
    * Wasted some time on trying to use regexes to track split beams which was unwise - also misread the brief so
      tracked the splits instead of the times a beam was split
* **Part 2** - Trickiest puzzle so far but my favourite nonetheless
    * Felt like recursion was definitely the way to go again but was tricky to work out exactly where to put this - not
      helped by it being a late night when I did this one
    * Made the mistake of adding all timelines together **not** just alternative ones, so my number was higher for a bit
    * Got the acceptance test passing but the answer is not coming out, some kind of endless recursion I would presume
    * After a while trying to debug the issue, not getting very far. Hard to know where I have gone wrong because I
      cannot manually calculate it and debugging a recursive function is quite difficult
    * I know there is an actual algo for this, but I couldn't remember it, the recursive way is definitely a dumpster
      fire of a method which doesn't at all scale
    * I lost the will to live so looked up the algo, felt sad whilst implementing it though so went back to trying to
      brute force my recursive method into working
    * It occurred to me that a lot of the path checking being done is repeated if a path intersects another one.
      Memoising the results of the `getPossibleTimelinesFromLine()` resulted in it completing pretty much instantly and
      got the right answer. So the logic was sound, just a huge amount of wasted work which collapsed at scale.
    * Recursion is definitely still not an optimal solution here, will aim to actually remember the algo next time.

## Day 08

* **Part 1** - Trickiest part 1 yet
    * Spent a while with my acceptance test failing due to my merging logic being wrong
    * Got all tests including the example passing - actual answer takes a while to run and is wrong though? Surprised by
      that and not initially obvious where to look
    * Checked the total number of positions in my circuits, and it is 1004 even though there are only 1000 positions in
      my input, guessing this is part of the problem
    * Running my `combineCircuits` function more than once solved it - not sorted the underlying issue but since this
      could just get scrapped in part 2 I won't about it too much
* **Part 2** - Biggest issue I had was not really understanding the where the 2 pairs came from initially
    * Once I understood the brief it wasn't actually too bad to implement, although I had spent a lot of time
      misunderstanding and trying to do other things
    * My solution worked but ran *very* slow - basically brute forcing the answer it feels like, will try to improve the
      speed maybe
    * Unsurprisingly, after some profiling, it was clear that my `getNearestPair` function was the culprit, I had a
      feeling that the double `for` loop would bite me at some point
    * Implemented some optimisations to the `getNearestPair` function to roughly half the number iterations - still slow
      overall though
    * Changing the excluded pairs from a set to a `HashMap` also improved perf significantly
    * It is still pretty slow but much better, there are algorithms that improve these which I would apply if this was
      production code

## Day 09

* **Part 1** - One of the easiest part 1s yet
    * Didn't bother writing any tests other than my acceptance test at this point as the method to solve this was very
      obvious to me
    * Expecting part 2 to be rough based on the ease of part 1
* **Part 1**
    * Immediately seemed likely that bounding boxes was going to be the way to go
    * Immediately became obvious that my `getBoundingBoxes` implementation was not going to be performant enough
    * Got it working much quicker but some complex issues when dealing with the top left corner for points that could
      have more than one top left corner
    * Got `getBoundingBoxes` to run super quick now, and works perfectly on the example data. Answer is still wrong for
      the input data though, no obvious issue that I can see
    * Thought I figured out the issue - tests are still passing but answer is still wrong (although different from
      before)
    * In the end I wasn't far off with my solution but every time I found an edge case I made the code more and more of
      a mess, until it was quite clear I had gone pretty far astray
    * Looked up some ways to do this to save my sanity and implemented a neat solution which worked