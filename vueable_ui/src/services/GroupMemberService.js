import http from "../http-common"; 

class GroupMemberService {
  getAllGroupMembers(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/groupMember/groupMembers`, searchDTO);
  }
 

  get(groupMemberId) {
    return this.getRequest(`/groupMember/${groupMemberId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/groupMember?field=${matchData}`, null);
  }

  addGroupMember(data) {
    return http.post("/groupMember/addGroupMember", data);
  }

  update(data) {
  	return http.post("/groupMember/updateGroupMember", data);
  }
  
  uploadImage(data,groupMemberId) {
  	return http.postForm("/groupMember/uploadImage/"+groupMemberId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new GroupMemberService();
