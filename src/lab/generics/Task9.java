package lab.generics;

import java.util.ArrayList;
import java.util.List;

public class Task9 {
    static <T> T pick(T x, T y, boolean first) {
        return first ? x : y;
    }

    public static void main(String[] args) {
        List<String> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        System.out.println(a.getClass() == b.getClass());

        System.out.println(pick("A", "B", false) + pick(1, 2, true));

        Pair<String, Integer> p = new Pair<>("k", 4);
        Pair<Integer, String> s = p.swap();
        System.out.println(s.getFirst() * 2 + s.getSecond());

        MyStack<Character> st = new MyStack<>();
        for (char c : "generic".toCharArray()) {
            st.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while (st.size() > 3) {
            sb.append(st.pop());
        }
        System.out.println(sb + " " + st.peek());
    }
}