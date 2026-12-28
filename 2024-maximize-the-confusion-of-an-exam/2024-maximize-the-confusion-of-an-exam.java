class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {

        int i = 0;
        int j = 0;
        int countF = 0;
        int countT = 0;
        int maxLen = 0;

        while(j < answerKey.length()){


            if(answerKey.charAt(j) == 'F'){
                 countF++;
              }else{
                  countT++;
                 }

            while(Math.min(countF,countT) > k ){

                if(answerKey.charAt(i) == 'T'){

                    countT--;

                   }else{

                     countF--;
                 }

                i++;
            }

            maxLen = Math.max(maxLen, j - i + 1);

            j++;
        }
        
        return maxLen;

    }
}