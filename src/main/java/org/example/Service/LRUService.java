package org.example.Service;

import jakarta.transaction.Transactional;
import org.example.DTO.InsertRequest;
import org.example.Entity.LRUEntity;
import org.example.Repository.LRURepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LRUService {

    @Autowired
    LRURepository repository;

    @Value("${lru.cache.cacheSize:5}")
    int cacheCapacity;

    @Transactional
    public boolean insertLRUCacheData(InsertRequest insertRequest){

        List<LRUEntity> all = repository.findAll();
            int initalCapacity = all.size();
            if (initalCapacity == cacheCapacity) {
                Optional<LRUEntity> byOrder = repository.findByOrder(1);
                if(byOrder.isPresent()){
                    repository.delete(byOrder.get());
                }
                if(byOrder.isEmpty()){
                    return false;
                }
            }
            if (initalCapacity < cacheCapacity) {
                if (!insertRequest.key().isEmpty() && !insertRequest.keyValue().isEmpty()) {
                    LRUEntity lruEntity = new LRUEntity();
                    lruEntity.setKey(insertRequest.key());
                    lruEntity.setKeyValue(insertRequest.keyValue());
                    lruEntity.setOrder(0);
                    repository.save(lruEntity);
                }
            }

        return  true;
    }

    @Transactional
    public  boolean getLRUKey(String key){

        Optional<LRUEntity> byKey = repository.findByKey(key);
        Optional<LRUEntity> byOrder = repository.findByOrder(1);
        if(byKey.isEmpty()){
            return false;
        }

        if(byKey.isPresent()){
            if(byOrder.isPresent()){
                LRUEntity obj1=byOrder.get();
                obj1.setOrder(0);
                repository.save(obj1);
            }
            LRUEntity obj=byKey.get();
            obj.setOrder(1);
            repository.save(obj);
            return true;
        }
        return true;
    }

    @Transactional
    public boolean deleteLRUKey(String key){

        Optional<LRUEntity> byKey = repository.findByKey(key);
        if(byKey.isEmpty()){
            return false;
        }
        if(byKey.isPresent()){
            repository.delete(byKey.get());
        }
        return true;
    }

    @Transactional
    public  boolean deleteData(){

        List<LRUEntity> all = repository.findAll();
        if(all.isEmpty()){
            return false;
        }

        if(!all.isEmpty()){

            for(LRUEntity entity :all){
                repository.delete(entity);
            }
        }
        return true;
    }
}
