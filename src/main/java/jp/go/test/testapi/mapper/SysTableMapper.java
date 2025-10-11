package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.dto.A03Dto;
import jp.go.test.testapi.dto.ASys02Dto;
import jp.go.test.testapi.dto.C05Dto;
import jp.go.test.testapi.dto.SysTableDto;
import jp.go.test.testapi.sql.SysTableSqlProvider;

@Mapper
public interface SysTableMapper {
	  
	@SelectProvider(method = "getASYS01", type = SysTableSqlProvider.class)
	List<SysTableDto> getASYS01(@Param("keyCode") String keyCode);

	@SelectProvider(method = "getASYS02", type = SysTableSqlProvider.class)
	List<ASys02Dto> getASYS02();
	
	@SelectProvider(method = "getA03", type = SysTableSqlProvider.class)
	List<A03Dto> getA03();

	@SelectProvider(method = "getC05", type = SysTableSqlProvider.class)
	List<C05Dto> getC05();
}
