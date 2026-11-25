package lk.ijse.containermanagementsystem.model.enums;

public enum UserStatus {
    ACTIVE{
        @Override
        public String getName() {
            return "Active";
        }
        
    },
    
    INACTIVE{
        @Override
        public String getName() {
            return "Inactive";
        }
        
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
}
