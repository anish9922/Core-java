public class LoginSecurityAnalyzer {
    public static void main(String[] args) {
        String[] loginResults = {"SUCCESS", "FAILED", "FAILED", "FAILED", "SUCCESS", "FAILED", "FAILED", "FAILED", "FAILED", "SUCCESS" }; 
        int failedAttempt = 0;

        for(int i=0;i<loginResults.length;i++){
                if (loginResults[i].equals("SUCCESS")) {
                    failedAttempt = 0;
                }else if (loginResults[i].equals("FAILED")) {
                    failedAttempt++;

                    if (failedAttempt == 3) {
                        System.out.println("WARNING: Multiple login failures detected");
                    }

                    if (failedAttempt == 4) {
                        System.out.println("CRITICAL: Account temporarily locked");
                    break;
                    }
                }
        }
    }
}
