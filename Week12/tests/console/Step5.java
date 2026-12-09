import edu.javaapp.Page;
public class Step5 { public static void main(String[] a) {
  Object[][] cases = {{"1",23},{"2",23},{"5",23},{"2",12},{"3",12},{null,12},{"-3",23},{"abc",23},{"999",12},{"1",0}};
  System.out.println("요청 page | 건수 | number | totalPages | offset | 번호 링크");
  for (Object[] c : cases) { Page p = new Page((String)c[0], (Integer)c[1]);
    System.out.printf("%-9s | %4d | %6d | %10d | %6d | %d~%d%n", c[0], c[1], p.getNumber(), p.getTotalPages(), p.getOffset(), p.getStart(), p.getEnd()); }
}}
