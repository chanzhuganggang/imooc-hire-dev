package com.imooc.service;

import com.imooc.pojo.bo.SearchResumesBO;
import com.imooc.pojo.eo.SearchResumesEO;
import com.imooc.utils.PagedGridResult;

import java.util.List;

/**
 * 简历检索service
 */
public interface ResumeSearchService {

    /**
     * 改造重构简历数据并且输入es
     * 
     * @param userId
     */
    public void transformAndFlush(String userId);

    /**
     * 搜索简历 (es检索)
     * @param searchResumesBO
     * @return
     */
    public PagedGridResult searchResumesByES(SearchResumesBO searchResumesBO,
                                             Integer page,
                                             Integer pageSize);

    /**
     * 根据ids检索es中的简历列表
     * @param ids
     * @return
     */
    public List<SearchResumesEO> searchCollectResumes(List<String> ids);

}
