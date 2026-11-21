package lk.ijse.containermanagementsystem.model.enums;

public enum ContainerType {
    
    DRY_STORAGE{
        @Override
        public String getName(){
            return "Dry Storage";
        }
        
        @Override
        public String getDescription() {
            return "Fully enclosed, weatherproof";
        }
    },
    
    HIGH_CUBE{
        @Override
        public String getName(){
            return "High Cube";
        }
        
        @Override
        public String getDescription(){
            return "30cm taller than standard";
        }
    },
    
    FLAT_RACK{
        @Override
        public String getName(){
            return "Flat Rack";
        }
        
        @Override
        public String getDescription(){
            return "Collapsible end walls";
        }
    },
    
    OPEN_TOP{
        @Override
        public String getName(){
            return "Open Top";
        }
        
        @Override
        public String getDescription(){
            return "Removable tarpaulin roof";
        }
    },
    
    OPEN_SIDE{
        @Override
        public String getName(){
            return "Open Side";
        }
        
        @Override
        public String getDescription(){
            return "Full-length side doors";
        }
    },
    
    DOUBLE_DOOR{
        @Override
        public String getName(){
            return "Double Door";
        }
        
        @Override
        public String getDescription(){
            return "Doors on both ends";
        }
    },
    
    REFRIGERATED{
        @Override
        public String getName(){
            return "Reefer";
        }
        
        @Override
        public String getDescription(){
            return "Active cooling, needs shore power";
        }
    },
    
    TANK{
        @Override
        public String getName(){
            return "ISO Tank";
        }
        
        @Override
        public String getDescription(){
            return "Cylindrical tank in ISO frame";
        }
    },
    
    FLAT_BED{
        @Override
        public String getName(){
            return "Flat Bed";
        }
        
        @Override
        public String getDescription(){
            return "No walls or roof";
        }
    },
    
    VENTILATED{
        @Override
        public String getName(){
            return "Ventilated";
        }
        
        @Override
        public String getDescription(){
            return "Passive/active air circulation";
        }
    };

    @Override
    public String toString() {
        return getName();
    }
        
    public abstract String getName();
    public abstract String getDescription();
}
