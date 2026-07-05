package com.mycompany.aproject;
import javax.swing.JOptionPane;

/*
  يعطيك ألف العافية دكتور حبيت أعمل فكرة بما انو كل واحد من الطلاب كلام اشكال الوان عن المشروع
الي كان بقول انو معنا الواجهات الرسومية والي لا ف حبيت اعمل البروجيكت بدعم الكونسول وكمان فيه واجهة رسومية  
وبالنسبة للكومينتس الموجودة انا حطيتها عشان يمكن أعدل البرنامج وأحسنو مستقبلا ف خليتهم عشات أسهل على حالي التعديل  
ويعطيك ألف عافية يارب  
*/

public class AProject 
{

    public static void main(String[] args) 
    {

        String[] options = {"Graphical Interface (GUI)", "Console Interface"};

        int choice = JOptionPane.showOptionDialog(
            null,
            "Welcome to the Math Equation Solver!\nPlease choose an interface:",
            "Math Equation Solver",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == 0)
        {
            // GUI mode
            new Calculator("Math Equation Solver");
        }
        
        else
        {
            // Console mode (also works if the dialog is closed)
            ConsoleUI.run();
        }
    }
}
