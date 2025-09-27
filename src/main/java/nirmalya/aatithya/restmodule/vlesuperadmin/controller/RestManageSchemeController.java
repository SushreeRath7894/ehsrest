package nirmalya.aatithya.restmodule.vlesuperadmin.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestTestListModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;
import nirmalya.aatithya.restmodule.vlesuperadmin.dao.RestManageSchemeDao;

@RestController
@RequestMapping(value = "vlesuperadmin/")
public class RestManageSchemeController {
	Logger logger = LoggerFactory.getLogger(RestManageSchemeController.class);

	@Autowired
	RestManageSchemeDao restManageSchemeDao;

	/*
	 * Post mapping for Stakeholder
	 */

	@RequestMapping(value = "rest-addStakeholder", method = { RequestMethod.POST })
	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> addStakeholder(
			@RequestBody RestManageTestToVleModel restManageTestToVleModel) {
		logger.info("Method : addStakeholder starts");

		logger.info("Method : addStakeholder ends");
		return restManageSchemeDao.addStakeholder(restManageTestToVleModel);
	}

	/*
	 * For view Stakeholder
	 */
	@GetMapping(value = "rest-getStakeHolderView")
	public JsonResponse<List<RestTestListModel>> getStakeHolderView() {
		logger.info("Method :getStakeHolderView starts");

		logger.info("Method :getStakeHolderView endss");
		return restManageSchemeDao.getStakeHolderView();

	}

	// EDIT Stakeholder

	@RequestMapping(value = "rest-getStakeholderEdit", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> getStakeholderEdit(
			@RequestParam String stakeholderId) {
		logger.info("Method : getStakeholderEdit rest starts");

		logger.info("Method :getStakeholderEdit rest ends");
		return restManageSchemeDao.getStakeholderEdit(stakeholderId);
	}

	@RequestMapping(value = "rest-addSchemeToVle", method = { RequestMethod.POST })
	public JsonResponse<Object> addSchemeToVle(@RequestBody RestManageTestToVleModel restSchemeToVleAssignModel) {
		logger.info("Method : addSchemeToVle starts");

		logger.info("Method : addSchemeToVle ends");
		return restManageSchemeDao.addSchemeToVle(restSchemeToVleAssignModel);
	}

	// modify

	@RequestMapping(value = "rest-modifyAssignVle", method = { RequestMethod.POST })
	public JsonResponse<Object> modifyAssignVle(@RequestBody RestManageTestToVleModel restSchemeToVleAssignModel) {
		logger.info("Method : modifyAssignVle starts");

		logger.info("Method : modifyAssignVle ends");
		return restManageSchemeDao.modifyAssignVle(restSchemeToVleAssignModel);
	}

	/*
	 * Post mapping for Add Package
	 */
	@PostMapping(value = "rest-viewPackageAddVles")
	public JsonResponse<Object> viewPackageAddVle(@RequestBody RestManageTestToVleModel employee) {
		logger.info("Method : viewPackageAddVle starts");

		logger.info("Method : viewPackageAddVle ends");
		return restManageSchemeDao.viewPackageAddVle(employee);
	}

	/*
	 * For view package list
	 */
	@GetMapping(value = "rest-viewPackageListssVle")
	public JsonResponse<List<RestTestListModel>> viewPackageListssVle(@RequestParam String selectedRowsString) {
		logger.info("Method :viewPackageListssVle starts");

		logger.info("Method :viewPackageListssVle endss");
		return restManageSchemeDao.viewPackageListssVle(selectedRowsString);

	}

	@PostMapping(value = "rest-addTestLists")
	public ResponseEntity<JsonResponse<List<RestManageTestToVleModel>>> addTestLists(
			@RequestBody List<RestManageTestToVleModel> restManageTestModel) {
		logger.info("Method :addTestLists starts");
		System.out.println(restManageTestModel);
		logger.info("Method :addTestLists endss");
		return restManageSchemeDao.addTestLists(restManageTestModel);
	}

	/*
	 * For view test list
	 */
	@GetMapping(value = "rest-viewSelectTestList")
	public JsonResponse<List<RestManageTestToVleModel>> viewSelectTestList() {
		logger.info("Method :viewSelectTestList starts");

		logger.info("Method :viewSelectTestList endss");
		return restManageSchemeDao.viewSelectTestList();

	}

	/*
	 * For view Scheme
	 */
	@GetMapping(value = "rest-getAllSchemeView")
	public JsonResponse<List<RestManageTestToVleModel>> getAllSchemeView() {
		logger.info("Method :getAllSchemeView starts");

		logger.info("Method :getAllSchemeView endss");
		return restManageSchemeDao.getAllSchemeView();

	}

	// EDIT Scheme

	@RequestMapping(value = "rest-getMakePakcage", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> getMakePakcage(
			@RequestParam String selectedRowsString) {
		logger.info("Method : getlMacfosEdit rest starts");

		logger.info("Method :getlMacfosEdit rest ends");
		return restManageSchemeDao.getMakePakcage(selectedRowsString);
	}

	@GetMapping(value = "rest-viewTestEdit")
	public JsonResponse<List<RestTestListModel>> viewTestEdit(@RequestParam String selectedRowsString) {
		logger.info("Method : viewTestEdit starts");

		logger.info("Method : viewTestEdit ends");
		return restManageSchemeDao.viewTestEdit(selectedRowsString);
	}

	@GetMapping(value = "rest-viewStakeholderEditList")
	public JsonResponse<List<RestManageTestToVleModel>> viewStakeholderEdit(@RequestParam String selectedRowsString) {
		logger.info("Method : viewStakeholderEdit starts");

		logger.info("Method : viewStakeholderEdit ends");
		return restManageSchemeDao.viewStakeholderEdit(selectedRowsString);
	}

	@GetMapping(value = "rest-viewTestAfterPackage")
	public JsonResponse<List<RestVleListModel>> viewTestAfterPackage(@RequestParam String pckgId) {
		logger.info("Method : viewTestAfterPackage starts" + pckgId);

		logger.info("Method : viewTestAfterPackage ends");
		return restManageSchemeDao.viewTestAfterPackage(pckgId);
	}

	@GetMapping(value = "rest-getAllTestnameListView-lists")
	public JsonResponse<List<RestTestListModel>> getAllTestnameListViews() {
		logger.info("Method :getAllTestnameListView starts");

		logger.info("Method :getAllTestnameListView endss");
		return restManageSchemeDao.getAllTestnameListViews();

	}

	// add Advance apply
	@PostMapping(value = "saveProjactDetails")
	public ResponseEntity<JsonResponse<Object>> saveProjactDetails(
			@RequestBody RestTestListModel model) {
		logger.info("Method : saveProjactDetails starts");

		logger.info("Method : saveProjactDetails ends");
		return restManageSchemeDao.saveProjactDetails(model);
	}
	
	
	@GetMapping(value = "/get-PackageAndTest-list")
	public ResponseEntity<JsonResponse<List<RestTestListModel>>> getPackageAndTestList(@RequestParam String projectId,@RequestParam String searchValue) {
		logger.info("Method : getPackageAndTestList starts");

		logger.info("Method : getPackageAndTestList ends");
		return restManageSchemeDao.getPackageAndTestList(projectId,searchValue);
	}
}
