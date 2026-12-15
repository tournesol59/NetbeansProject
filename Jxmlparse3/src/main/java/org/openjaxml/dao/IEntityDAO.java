package org.openjaxml.dao;

import java.util.List;

public interface IEntityDAO<T> {
   
	public List<T> findAll();
        
        public T save(T obj);
        
        public void update(T obj);
}
