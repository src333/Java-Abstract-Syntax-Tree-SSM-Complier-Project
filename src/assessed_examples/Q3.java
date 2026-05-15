package assessed_examples;

import ast.*;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * This example outputs 654321 21 3, each on a separate line.
 */
public class Q3 {

    public static void main(String[] args) throws IOException {
        String exampleName = MethodHandles.lookup().lookupClass().getSimpleName();
        Path outpath = Paths.get("ssma/"+ exampleName + ".ssma");
        // Notes:
        //  print: like println except it doesn't output a newline
        //  newline: outputs a newline
        //  boolean conditions:
        //      where a boolean value would normally be expected (in the condition
        //      of a while loop, for example) zero is treated as false and all other
        //      values are treated as true.
        //
        // begin
        //  x := 6;
        //  while (x) {
        //      print x;
        //      y := y + x;
        //      x := x - 1;
        //  }
        //  newline;
        //  while (y) {
        //      println y;
        //      y := y / 7;
        //  }
        // end
        // ============================================================
        Program p = new Program(
                new StmAssign(
                        "x",
                        new ExpInteger(6)
                ),
                new StmWhile(
                        new ExpString("x"),
                        new StmBody(
                                new StmPrint(
                                        new ExpString("x")),
                                new StmAssign(
                                        "y",
                                        new ExpPlus(
                                                new ExpString("y"),
                                                new ExpString("x")
                                        )

                                ),
                                new StmAssign(
                                        "x",
                                        new ExpMin(
                                                new ExpString("x"),
                                                new ExpInteger(1)
                                        )
                                )
                        )

                ),
                new StmNewLine(),
                new StmWhile(
                        new ExpString("y"),
                        new StmBody(
                                new StmPrintln(
                                        new ExpString("y")
                                ),
                                new StmAssign("y",
                                        new ExpDiv(
                                                new ExpString("y"),
                                                new ExpInteger(7)
                                        )
                                )
                        )
                )
        );
        // ============================================================

        System.out.println("Compiling " + exampleName + "...");
        p.compile();
        System.out.println("Writing...");
        AST.write(outpath);
        System.out.println("... SSM assembly code written to " + outpath);
    }
}
