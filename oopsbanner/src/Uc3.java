public class Uc3 {
    public static String[] getOPattern() {
        return new String[]{
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        };
    }

    public static String[] getPPattern() {
        return new String[]{
                "******  ",
                "**    **",
                "**    **",
                "******  ",
                "**      ",
                "**      ",
                "**      ",
                "**      "
        };
    }

    public static String[] getSPattern() {
        return new String[]{
                " ****** ",
                "**      ",
                "**      ",
                " *****  ",
                "      **",
                "      **",
                "      **",
                "******  "
        };
    }

    public static String[] print(String[] a, String[] b, String[] c) {
        String[] reuslt = new String[a.length];
        for (int i = 0; i < a.length; i++) {
            reuslt[i] = a[i] + " " + a[i] + " " + b[i] + " " + c[i];
        }
        return reuslt;
    }

    public static void main(String[] args) {


        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();
        String[] a = print(o, p, s);
        for (String line : a) {
            System.out.println(line);
        }

    }
}