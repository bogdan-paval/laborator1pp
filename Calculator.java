import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Calculator extends JFrame {
    JButton digits[] = {
            new JButton(" 0 "),
            new JButton(" 1 "),
            new JButton(" 2 "),
            new JButton(" 3 "),
            new JButton(" 4 "),
            new JButton(" 5 "),
            new JButton(" 6 "),
            new JButton(" 7 "),
            new JButton(" 8 "),
            new JButton(" 9 ")
    };

    JButton operators[] = {
            new JButton(" + "),
            new JButton(" - "),
            new JButton(" * "),
            new JButton(" / "),
            new JButton(" = "),
            new JButton(" C "),
            new JButton(" ( "),
            new JButton(" ) ")
    };

    String oper_values[] = {"+", "-", "*", "/", "=","","(",")"};

    String value;
    char operator;

    JTextArea area = new JTextArea(3, 5);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.setSize(230, 250);
        calculator.setTitle(" Java-Calc, PP Lab1 ");
        calculator.setResizable(false);
        calculator.setVisible(true);
        calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    Queue<Object> Postfixat(String a)
    {
        Stack<Character> stiva = new Stack<>();
        Queue<Object> rezultat = new LinkedList<>();
        int i=0;
        while(i<a.length())
        {
            int x=0;
            while(i<a.length() && Character.isDigit(a.charAt(i)))
            {
                x = x * 10 + (a.charAt(i) - '0');
                i++;
            }
            if(x!=0)
                rezultat.add(x);
            else if(a.charAt(i) == '(')
                stiva.push('(');
            else if(a.charAt(i) == ')')
            {
                while(!stiva.isEmpty() && stiva.peek()!='(')
                    rezultat.add(stiva.pop());
                if(!stiva.isEmpty())
                    stiva.pop();
            }
            else {
                switch (a.charAt(i))
            {
                case '+':
                case '-':
                    while(!stiva.isEmpty() && (stiva.peek()=='+' || stiva.peek()=='-' || stiva.peek()=='*' || stiva.peek()=='/'))
                        rezultat.add(stiva.pop());
                    break;
                case '*':
                default:
                    while(!stiva.isEmpty() && (stiva.peek()=='*' || stiva.peek()=='/' ))
                        rezultat.add(stiva.pop());
            }
            stiva.push(a.charAt(i));
            }
            if(x==0)
                i++;
        }
        while(!stiva.isEmpty())
            rezultat.add(stiva.pop());
        return rezultat;
    }

    public Calculator() {
        add(new JScrollPane(area), BorderLayout.NORTH);
        JPanel buttonpanel = new JPanel();
        buttonpanel.setLayout(new FlowLayout());

        for (int i=0;i<10;i++)
            buttonpanel.add(digits[i]);

        for (int i=0;i<8;i++)
            buttonpanel.add(operators[i]);

        add(buttonpanel, BorderLayout.CENTER);
        area.setForeground(Color.BLACK);
        area.setBackground(Color.WHITE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);

        for (int i=0;i<10;i++) {
            int finalI = i;
            digits[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    area.append(Integer.toString(finalI));
                }
            });
        }

        for (int i=0;i<8;i++){
            int finalI = i;
            operators[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    if (finalI == 5)
                        area.setText("");
                    else
                    if (finalI == 4) {

                        /*String lhs;
                        String rhs;
                        try {
                            lhs = area.getText().substring(0, area.getText().indexOf(operator + ""));
                            rhs = area.getText().substring(area.getText().indexOf(operator + "") + 1, area.getText().length());
                            switch (operator) {
                                case '+': area.append(" = " + ((Double.parseDouble(lhs) + Double.parseDouble(rhs)))); break;
                                case '-': area.append(" = " + ((Double.parseDouble(lhs) - Double.parseDouble(rhs)))); break;
                                case '/': area.append(" = " + ((Double.parseDouble(lhs) / Double.parseDouble(rhs)))); break;
                                case '*': area.append(" = " + ((Double.parseDouble(lhs) * Double.parseDouble(rhs)))); break;
                                default: area.setText(" "); break;

                            }
                        } catch (Exception e) {
                            area.setText(" !!!Probleme!!! ");
                        }*/
                    Queue<Object> postfixat;
                    postfixat = Postfixat(area.getText());
                    Stack<Object> stiva = new Stack<>();
                    while(!postfixat.isEmpty())
                    {
                        Object elem;
                        elem=postfixat.remove();
                        if(elem instanceof Integer)
                            stiva.push(elem);
                        else {
                            int a=(Integer) stiva.pop();
                            int b=(Integer) stiva.pop();
                            switch ((Character) elem) {
                                case '+':
                                    stiva.push(b+a);
                                    break;
                                case '-':
                                    stiva.push(b-a);
                                    break;
                                case '*':
                                    stiva.push(b*a);
                                    break;
                                default:
                                    stiva.push(b/a);
                            }
                        }
                    }
                    area.append(" = " + stiva.pop().toString());
                    }
                    else {
                        area.append(oper_values[finalI]);
                        operator = oper_values[finalI].charAt(0);
                    }
                }
            });
        }
    }
}