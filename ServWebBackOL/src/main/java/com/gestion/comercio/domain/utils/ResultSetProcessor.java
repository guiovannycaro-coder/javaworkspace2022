package com.gestion.comercio.domain.utils;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface ResultSetProcessor {
    public void process(ResultSet resultSet) throws SQLException;
}
