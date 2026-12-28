class Solution {
    public boolean checkValidString(String s) {
        int maxOpened = 0;
        int minOpened = 0;

        for(char c : s.toCharArray()){
            if(c == '('){
                maxOpened++;
                minOpened++;
            }else if(c == ')'){
                maxOpened--;
                minOpened--;

                if(maxOpened < 0){
                    return false;
                }

                 if(minOpened < 0){
                    minOpened = 0;
                }
            }else{
                maxOpened++;
                minOpened--;

                if(minOpened < 0){
                    minOpened = 0;
                }
            }
        }

        return minOpened == 0;
    }
}
