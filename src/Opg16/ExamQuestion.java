package Opg16;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

public class ExamQuestion {
    int number;
    Grade grade;

    public ExamQuestion(int number) {
        this.number = number;
        setGrade();
    }

    public void setGrade() {
        Random random = new Random();
        Grade[]grades = Grade.values();
        grade = grades[random.nextInt(grades.length)];
    }

    public String toString() {
        return "Number :" + number + " Grade: " + grade;
    }


    public static void main(String[] args) {
        ArrayList<ExamQuestion> questions = new ArrayList<>();

        for (int i = 1; i <= 14; i++) {
            questions.add(new ExamQuestion(i));
        }

        for(ExamQuestion q : questions){
            System.out.println(q);
        }

        try(PrintWriter pw = new PrintWriter(new FileWriter("questions.txt"))){
            for(ExamQuestion q : questions){
                pw.println(q);
            }
        }catch (Exception e){
            System.out.println("Noget gik galt: "+e.getMessage());
        }
    }
}

/*
Tider:
08-01 : 21:32
 */
