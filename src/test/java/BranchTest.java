import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BranchTest {

    @Test
    void testAddBranch() {
        Store store = new Store("Tech Store", "Main Branch");
        Store branch = new Store("Branch 1", "Sub Branch");
        Store branch2= new Store("Branch 2","Sub Branch");

        store.addBranch(branch);
        store.addBranch(branch2);
        assertEquals(2, store.getBranchCount());
    }

  
}
