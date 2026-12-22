package w10_11.records.expr;

import w10_11.records.expr.Expr.Add;
import w10_11.records.expr.Expr.Mul;
import w10_11.records.expr.Expr.Neg;
import w10_11.records.expr.Expr.Num;

public class ExprDemo {
    public static void main(String[] args) {
        Expr e = new Mul(new Num(1),                         // 1 * (2 + --3 + 0)
                new Add(new Add(new Num(2), new Neg(new Neg(new Num(3)))), new Num(0)));

        System.out.println(Exprs.show(e) + " = " + Exprs.eval(e));
        Expr s = Exprs.simplify(e);
        System.out.println(Exprs.show(s) + " = " + Exprs.eval(s));
        System.out.println(s);                   // generated toString of nested records
    }
}
