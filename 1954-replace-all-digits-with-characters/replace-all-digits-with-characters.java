class Solution {
    char shift(char ch,  char val){
        int value  = val - '0';
        ch = (char)(ch + value);


        return ch;

        
    }
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            if(i % 2 == 1){
                char ch = shift(s.charAt(i-1),s.charAt(i));
                sb.append(ch);

            }else{
            sb.append(s.charAt(i));
            }
        }
        return (sb.toString());
        
    }
}