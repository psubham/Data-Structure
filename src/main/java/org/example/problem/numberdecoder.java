//package org.example.problem;
//
//public class numberdecoder implements irunner{
//    @Override
//    public void runner() {
//        String no = "111060";
//        System.out.println(no);
//    }
//    int numdecode(String no){
//        if(no == null ||  no.isEmpty() || no.charAt(0) =='0')
//            return 0;
//        int dp[] = new int[no.length() +1];
//        dp[no.length()] = 1;
//        dp[no.length()-1] = no.charAt(no.length()-1) == '0'?0:1;
//        for(int i = no.length()-2 ; i >=0; i-- ){
//            if(no.charAt(i) == '0')
//                dp[i] = 0;
//            else{
//                dp[i] = dp[i+1];
//                if (i + 1 < no.length() && (no.charAt(i) == '1' || (no.charAt(i) == '2' && no.charAt(i + 1) <= '6'))) {
//                    dp[i] += dp[i + 2];
//                }
//            }
//        }
//        return
//    }
//}
