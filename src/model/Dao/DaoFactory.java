package model.Dao;

import config.Database;
import model.Dao.IMPL.DepartmentDaoIMPL;
import model.Dao.IMPL.SellerDaoIMPL;

public class DaoFactory {
    public  static SellerDao createSellerDao(){
        return new SellerDaoIMPL(Database.getConn());
    }

    public  static DepartmentDao createDepartmentDao(){
        return new DepartmentDaoIMPL(Database.getConn());
    }
}
