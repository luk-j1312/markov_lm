Programming Assignment 8:  Chat126


/******************************************************************************
 *  Approximate number of hours to complete this assignment
 ******************************************************************************/

Number of hours: 5


/******************************************************************************
 *  Paste two of your favorite, not too long, output fragments here. In
 *  addition to the pseudo-random text, indicate the order of your model
 *  and what text file you used.
 ******************************************************************************/

Fragment 1:
- Text file: trump-clinton3.txt
- Order: 7
- Fragment: He has a very beautiful hotel down on this topic. None of the LGBT 
communities.

Fragment 2:
- Text file: amendments.txt
- Order: 10
- Fragment: Article I.Congress shall assemble at least once in every year, 
and such person shall be otherwise re-examined in any criminal
case to be 
awitness against him


/******************************************************************************
 *  For the same input text file, run Chat126 with different values for the 
 *  order, k. What happens to the generated output as you change k? 
 *  Feel free to try additional values for k.
 *  
 ******************************************************************************/

> java-introcs Chat126 0 2000 < trump-clinton1.txt
> java-introcs Chat126 1 2000 < trump-clinton1.txt
> java-introcs Chat126 2 2000 < trump-clinton1.txt
> java-introcs Chat126 8 2000 < trump-clinton1.txt
> java-introcs Chat126 16 2000 < trump-clinton1.txt
> java-introcs Chat126 32 2000 < trump-clinton1.txt

As k increases, the generated text is more coherent and similar to the original 
text.

/******************************************************************************
 *  Consider the following code fragment:
 *     ST<String, boolean[]> voteLog = new ST<String, boolean[]>();
 *     boolean[] votes = new boolean[10];
 *     voteLog.put("Bradley", votes);
 *     votes[0] = true;
 *
 *  Is it necessary to execute the statement voteLog.put("Bradley", votes); to
 *  update this entry in the symbol table?  Explain why or why not?
 * 
 ******************************************************************************/
 
No, it's not necessary because the array is a reference type. Updating the array
as above is all one needs to do because it points to the same object that the ST
entry stores.

/******************************************************************************
 *  Did you encounter any serious problems? If so, please describe.
 ******************************************************************************/
 
No.

  
 
 
/******************************************************************************
 *  Write any other comments here.
 ******************************************************************************/
