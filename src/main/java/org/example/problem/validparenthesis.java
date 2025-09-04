package org.example.problem;

import org.example.problem.helper.LinkedNode;

import java.util.LinkedList;
import java.util.Stack;

public class validparenthesis implements irunner{
    @Override
    public void runner() {
        String s = "()[]{}";
        System.out.println(isValid(s));

    }
        public boolean isValid(String s) {
            Stack<Character> opStack = new Stack<Character>();
            for(int i = 0 ; i< s.length(); i++)
            {
                switch(s.charAt(i)){
                    case '(':
                        opStack.push('(');
                        break;
                    case ')':
                        if(opStack.empty() || opStack.peek() != '(')
                            return false;
                        opStack.pop();
                        break;
                    case '{':
                        opStack.push('{');
                        break;
                    case '}':
                        if(opStack.empty() || opStack.peek() != '{')
                            return false;
                        opStack.pop();
                        break;
                    case '[':
                        opStack.push('[');
                        break;
                    case ']':
                        if(opStack.empty() || opStack.peek() != '[')
                            return false;
                        opStack.pop();
                        break;
                    default:
                        return false;
                }
            }

            return opStack.empty()? true : false;
        }

}
