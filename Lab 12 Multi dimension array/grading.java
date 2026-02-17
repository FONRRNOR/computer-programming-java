public class grading {
    public static void main(String[] args) {
        char[][] answer = {

            {'A','B','A','C','C','D','E','E','A','D'},
            {'D','B','A','B','C','A','E','E','A','D'},
            {'E','D','D','A','C','B','E','E','A','D'},
            {'C','B','A','E','D','C','E','E','A','D'},
            {'A','B','D','C','C','D','E','E','A','D'},
            {'B','B','E','C','C','D','E','E','A','D'},
            {'B','B','A','C','C','D','E','E','A','D'},
            {'E','B','E','C','C','D','E','E','A','D'}};
        
        char[]key = {'D','B','D','C','C','D','A','E','A','D'};

        int score ;
        for (int student = 0; student < answer.length; student++){
            score = 0;
            for (int studentanswer = 0; studentanswer < answer[student].length; studentanswer++) {
                if (answer[student][studentanswer] == key[studentanswer] ){ score++; }
        }
        System.out.println("Student "+student+"'s corract count is "+score );

        }
    }
}