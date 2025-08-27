
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Options</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalOptions = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalOptions">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Option</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="OptionId" type="text" placeholder="Enter OptionId" v-model="optionToAdd.optionId"></base-input>
  <base-input label="Description" type="text" placeholder="Enter Description" v-model="optionToAdd.description"></base-input>
  <base-input label="Votes" type="text" placeholder="Enter Votes" v-model="optionToAdd.votes"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Options</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="options" :row-key="record => record.OptionId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="optionId" slot-scope="dataIndex">
	              	<router-link  :to="`/option/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <OptionPictureView :options="options" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import OptionService from "../services/OptionService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import OptionPictureView from './OptionPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const optionsColumns = [
  "optionId",
  "optionId"
]

export default {
  props: {
    options: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    OptionPictureView
  },

  data() {
    return {
      modalOptions: false,
        isTableView: false,

      columns: [
        {
          title: 'Option Id',
		dataIndex: 'optionId',
          visible: true,
          scopedSlots: { customRender: 'optionId' },
          sorter: true
          //sorter: (a, b) => a.optionId - b.optionId,
          //sorter: (a, b) => a.optionId.localeCompare(b.optionId),
        },
        {
          title: 'Description',
		dataIndex: 'description',
          visible: true,
          scopedSlots: { customRender: 'description' },
          sorter: true
          //sorter: (a, b) => a.description - b.description,
          //sorter: (a, b) => a.description.localeCompare(b.description),
        },
        {
          title: 'Votes',
		dataIndex: 'votes',
          visible: true,
          scopedSlots: { customRender: 'votes' },
          sorter: true
          //sorter: (a, b) => a.votes - b.votes,
          //sorter: (a, b) => a.votes.localeCompare(b.votes),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} options`,
			},

			options: [],
			optionToAdd: {},

			optionsTable: {
				columns: [...optionsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'optionId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForOptionsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderOptionsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let optionsTableData = [];
			for (let i = 0; i < this.options.length; i++) {
				optionsTableData.push({
					id: i,
					optionId: this.options[i].optionId,
					optionId: this.options[i].optionId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-options', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToProfileDetail(id) {
	      this.$router.push({ name: 'ProfileDetail', params: { profileId: id.toString() }})
	    },
	    routingToPostDetail(id) {
	      this.$router.push({ name: 'PostDetail', params: { postId: id.toString() }})
	    },
	    routingToCommentDetail(id) {
	      this.$router.push({ name: 'CommentDetail', params: { commentId: id.toString() }})
	    },
	    routingToLikeDetail(id) {
	      this.$router.push({ name: 'LikeDetail', params: { likeId: id.toString() }})
	    },
	    routingToPictureDetail(id) {
	      this.$router.push({ name: 'PictureDetail', params: { pictureId: id.toString() }})
	    },
	    routingToVideoDetail(id) {
	      this.$router.push({ name: 'VideoDetail', params: { videoId: id.toString() }})
	    },
	    routingToEventDetail(id) {
	      this.$router.push({ name: 'EventDetail', params: { eventId: id.toString() }})
	    },
	    routingToGroupDetail(id) {
	      this.$router.push({ name: 'GroupDetail', params: { groupId: id.toString() }})
	    },
	    routingToGroupMemberDetail(id) {
	      this.$router.push({ name: 'GroupMemberDetail', params: { groupMemberId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToFriendRequestDetail(id) {
	      this.$router.push({ name: 'FriendRequestDetail', params: { friendRequestId: id.toString() }})
	    },
	    routingToActivityLogDetail(id) {
	      this.$router.push({ name: 'ActivityLogDetail', params: { activityLogId: id.toString() }})
	    },
	    routingToPollDetail(id) {
	      this.$router.push({ name: 'PollDetail', params: { pollId: id.toString() }})
	    },
	    routingToOptionDetail(id) {
	      this.$router.push({ name: 'OptionDetail', params: { optionId: id.toString() }})
	    },
	    routingToReportDetail(id) {
	      this.$router.push({ name: 'ReportDetail', params: { reportId: id.toString() }})
	    },
	    routingToBadgeDetail(id) {
	      this.$router.push({ name: 'BadgeDetail', params: { badgeId: id.toString() }})
	    },
	    routingToSubscriptionDetail(id) {
	      this.$router.push({ name: 'SubscriptionDetail', params: { subscriptionId: id.toString() }})
	    },
	    routingToAdvertisementDetail(id) {
	      this.$router.push({ name: 'AdvertisementDetail', params: { advertisementId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalOptions = false;
	
	      const currentDate = new Date().getTime();
	      this.optionToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.optionToAdd);
	      console.log(jsonData);
	      
	      const res = await OptionService.addOption(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderOptionsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.option-link {
	color: #11ba81;
}

</style>
