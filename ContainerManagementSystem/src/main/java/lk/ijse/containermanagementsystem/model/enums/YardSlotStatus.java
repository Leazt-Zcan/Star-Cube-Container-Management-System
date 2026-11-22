package lk.ijse.containermanagementsystem.model.enums;

public enum YardSlotStatus {
    OCCUPIED {
        @Override
        public String getName() {
            return "Occupied";
        }
        
    },
    
    FREE {
        @Override
        public String getName() {
            return "Free";
        }
        
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}
