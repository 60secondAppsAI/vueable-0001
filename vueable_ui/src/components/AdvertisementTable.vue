
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Advertisements</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAdvertisements = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAdvertisements">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Advertisement</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AdvertisementId" type="text" placeholder="Enter AdvertisementId" v-model="advertisementToAdd.advertisementId"></base-input>
  <base-input label="CompanyName" type="text" placeholder="Enter CompanyName" v-model="advertisementToAdd.companyName"></base-input>
  <base-input label="Price" type="text" placeholder="Enter Price" v-model="advertisementToAdd.price"></base-input>
  <base-input label="Content" type="text" placeholder="Enter Content" v-model="advertisementToAdd.content"></base-input>
  <base-input label="DisplayDate" type="text" placeholder="Enter DisplayDate" v-model="advertisementToAdd.displayDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Advertisements</span>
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
            <a-table :columns="columnsBound" :data-source="advertisements" :row-key="record => record.AdvertisementId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="advertisementId" slot-scope="dataIndex">
	              	<router-link  :to="`/advertisement/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <AdvertisementPictureView :advertisements="advertisements" />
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
import AdvertisementService from "../services/AdvertisementService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AdvertisementPictureView from './AdvertisementPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const advertisementsColumns = [
  "advertisementId",
  "advertisementId"
]

export default {
  props: {
    advertisements: {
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
    AdvertisementPictureView
  },

  data() {
    return {
      modalAdvertisements: false,
        isTableView: false,

      columns: [
        {
          title: 'Advertisement Id',
		dataIndex: 'advertisementId',
          visible: true,
          scopedSlots: { customRender: 'advertisementId' },
          sorter: true
          //sorter: (a, b) => a.advertisementId - b.advertisementId,
          //sorter: (a, b) => a.advertisementId.localeCompare(b.advertisementId),
        },
        {
          title: 'Company Name',
		dataIndex: 'companyName',
          visible: true,
          scopedSlots: { customRender: 'companyName' },
          sorter: true
          //sorter: (a, b) => a.companyName - b.companyName,
          //sorter: (a, b) => a.companyName.localeCompare(b.companyName),
        },
        {
          title: 'Price',
		dataIndex: 'price',
          visible: true,
          scopedSlots: { customRender: 'price' },
          sorter: true
          //sorter: (a, b) => a.price - b.price,
          //sorter: (a, b) => a.price.localeCompare(b.price),
        },
        {
          title: 'Content',
		dataIndex: 'content',
          visible: true,
          scopedSlots: { customRender: 'content' },
          sorter: true
          //sorter: (a, b) => a.content - b.content,
          //sorter: (a, b) => a.content.localeCompare(b.content),
        },
        {
          title: 'Display Date',
		dataIndex: 'displayDate',
          visible: true,
          scopedSlots: { customRender: 'displayDate' },
          sorter: true
          //sorter: (a, b) => a.displayDate - b.displayDate,
          //sorter: (a, b) => a.displayDate.localeCompare(b.displayDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} advertisements`,
			},

			advertisements: [],
			advertisementToAdd: {},

			advertisementsTable: {
				columns: [...advertisementsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'advertisementId',           // Column to sort by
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
			this.$root.$emit('searchQueryForAdvertisementsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderAdvertisementsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let advertisementsTableData = [];
			for (let i = 0; i < this.advertisements.length; i++) {
				advertisementsTableData.push({
					id: i,
					advertisementId: this.advertisements[i].advertisementId,
					advertisementId: this.advertisements[i].advertisementId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-advertisements', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalAdvertisements = false;
	
	      const currentDate = new Date().getTime();
	      this.advertisementToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.advertisementToAdd);
	      console.log(jsonData);
	      
	      const res = await AdvertisementService.addAdvertisement(jsonData);
	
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
	    this.renderAdvertisementsTable();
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

.advertisement-link {
	color: #11ba81;
}

</style>
