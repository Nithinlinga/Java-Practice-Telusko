public class QuestionService {
    Question[] questions=new Question[5]; 
    public QuestionService(){
        questions[0]=new Question(1,"what", "java","CPP","Python","Py","Java");
        questions[1]=new Question(2,"when", "123","233","231","234","123");
        questions[2]=new Question(3,"where", "Hyd","Che","CBE","BEN","Hyd");
        questions[3]=new Question(4,"how", "bus","train","flight","ship","bus");
        questions[4]=new Question(5,"why", "bus","train","flight","ship","bus");
    }
    public void displayQuestions(){
        for(Question q: questions){
            System.out.println(q);
        }
    }   
}
