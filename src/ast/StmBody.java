package ast;

import java.util.ArrayList;
import java.util.List;

public class StmBody extends Stm {

    private List<Stm> blockList;

    public StmBody(List<Stm> blockList) {
        this.blockList = new ArrayList<>(blockList);
    }

    public StmBody(Stm... blockList){
        this.blockList = new ArrayList<>();
        for (Stm stm : blockList){
            this.blockList.add(stm);
        }
    }




    @Override
    public void compile() {
        for (Stm stm : blockList){
            stm.compile();
        }
    }
}
