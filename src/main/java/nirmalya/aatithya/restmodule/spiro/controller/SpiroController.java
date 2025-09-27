package nirmalya.aatithya.restmodule.spiro.controller;

import java.io.IOException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.spiro.dao.SpiroDao;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestModel;

@RestController
@RequestMapping("api/")
public class SpiroController {

	@Autowired
	SpiroDao spiroDao;

	Logger logger = LoggerFactory.getLogger(SpiroController.class);

	/*
	 * @PostMapping(value = "/post-test-report-spiro") public
	 * ResponseEntity<JsonResponse<Object>> postTestReportSpiro(@RequestBody
	 * SpiroTestModel spiroDetails) { System.out.println("@@@@@@@@@" +
	 * spiroDetails); return spiroDao.postTestReportSpiro(spiroDetails); }
	 */

	@PostMapping(value = "/post-test-report-spiro")
	public ResponseEntity<JsonResponse<Object>> postTestReportSpiro(@RequestBody SpiroTestModel data)
			throws IOException {
		logger.info("Method : postTestReportSpiro starts");

		logger.info("Method : postTestReportSpiro ends");
		return spiroDao.postTestReportSpiro(data);
	}
	/*
	 * @PostMapping(value = "/post-test-report-spiro") public
	 * ResponseEntity<JsonResponse<Map<String, Object>>>
	 * postTestReportSpiro(@RequestBody SpiroTestModel spiroDetails) {
	 * System.out.println(spiroDetails); return
	 * spiroDao.postTestReportSpiro(spiroDetails); }
	 */

}
