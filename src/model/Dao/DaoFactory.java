package model.Dao;

import model.Dao.IMPL.DepartmentDaoIMPL;
import model.Dao.IMPL.SellerDaoIMPL;

public class DaoFactory {
    public  static SellerDao createSellerDao(){
        return new SellerDaoIMPL();
    }

    public  static DepartmentDao createDepartmentDao(){
        return new DepartmentDaoIMPL();
    }
}
