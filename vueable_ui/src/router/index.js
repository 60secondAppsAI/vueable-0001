import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Profiles from  '@/pages/Profiles.vue';
import ProfileDetail from  '@/pages/ProfileDetail.vue';
import Posts from  '@/pages/Posts.vue';
import PostDetail from  '@/pages/PostDetail.vue';
import Comments from  '@/pages/Comments.vue';
import CommentDetail from  '@/pages/CommentDetail.vue';
import Likes from  '@/pages/Likes.vue';
import LikeDetail from  '@/pages/LikeDetail.vue';
import Pictures from  '@/pages/Pictures.vue';
import PictureDetail from  '@/pages/PictureDetail.vue';
import Videos from  '@/pages/Videos.vue';
import VideoDetail from  '@/pages/VideoDetail.vue';
import Events from  '@/pages/Events.vue';
import EventDetail from  '@/pages/EventDetail.vue';
import Groups from  '@/pages/Groups.vue';
import GroupDetail from  '@/pages/GroupDetail.vue';
import GroupMembers from  '@/pages/GroupMembers.vue';
import GroupMemberDetail from  '@/pages/GroupMemberDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import FriendRequests from  '@/pages/FriendRequests.vue';
import FriendRequestDetail from  '@/pages/FriendRequestDetail.vue';
import ActivityLogs from  '@/pages/ActivityLogs.vue';
import ActivityLogDetail from  '@/pages/ActivityLogDetail.vue';
import Polls from  '@/pages/Polls.vue';
import PollDetail from  '@/pages/PollDetail.vue';
import Options from  '@/pages/Options.vue';
import OptionDetail from  '@/pages/OptionDetail.vue';
import Reports from  '@/pages/Reports.vue';
import ReportDetail from  '@/pages/ReportDetail.vue';
import Badges from  '@/pages/Badges.vue';
import BadgeDetail from  '@/pages/BadgeDetail.vue';
import Subscriptions from  '@/pages/Subscriptions.vue';
import SubscriptionDetail from  '@/pages/SubscriptionDetail.vue';
import Advertisements from  '@/pages/Advertisements.vue';
import AdvertisementDetail from  '@/pages/AdvertisementDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/users',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/profiles',
		name: 'Profiles',
		layout: DefaultLayout,
		component: Profiles,
	},
	{
	    path: '/profile/:profileId', 
	    name: 'ProfileDetail',
		layout: DefaultLayout,
	    component: ProfileDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/posts',
		name: 'Posts',
		layout: DefaultLayout,
		component: Posts,
	},
	{
	    path: '/post/:postId', 
	    name: 'PostDetail',
		layout: DefaultLayout,
	    component: PostDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/comments',
		name: 'Comments',
		layout: DefaultLayout,
		component: Comments,
	},
	{
	    path: '/comment/:commentId', 
	    name: 'CommentDetail',
		layout: DefaultLayout,
	    component: CommentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/likes',
		name: 'Likes',
		layout: DefaultLayout,
		component: Likes,
	},
	{
	    path: '/like/:likeId', 
	    name: 'LikeDetail',
		layout: DefaultLayout,
	    component: LikeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/pictures',
		name: 'Pictures',
		layout: DefaultLayout,
		component: Pictures,
	},
	{
	    path: '/picture/:pictureId', 
	    name: 'PictureDetail',
		layout: DefaultLayout,
	    component: PictureDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/videos',
		name: 'Videos',
		layout: DefaultLayout,
		component: Videos,
	},
	{
	    path: '/video/:videoId', 
	    name: 'VideoDetail',
		layout: DefaultLayout,
	    component: VideoDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/events',
		name: 'Events',
		layout: DefaultLayout,
		component: Events,
	},
	{
	    path: '/event/:eventId', 
	    name: 'EventDetail',
		layout: DefaultLayout,
	    component: EventDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/groups',
		name: 'Groups',
		layout: DefaultLayout,
		component: Groups,
	},
	{
	    path: '/group/:groupId', 
	    name: 'GroupDetail',
		layout: DefaultLayout,
	    component: GroupDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/groupMembers',
		name: 'GroupMembers',
		layout: DefaultLayout,
		component: GroupMembers,
	},
	{
	    path: '/groupMember/:groupMemberId', 
	    name: 'GroupMemberDetail',
		layout: DefaultLayout,
	    component: GroupMemberDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/friendRequests',
		name: 'FriendRequests',
		layout: DefaultLayout,
		component: FriendRequests,
	},
	{
	    path: '/friendRequest/:friendRequestId', 
	    name: 'FriendRequestDetail',
		layout: DefaultLayout,
	    component: FriendRequestDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/activityLogs',
		name: 'ActivityLogs',
		layout: DefaultLayout,
		component: ActivityLogs,
	},
	{
	    path: '/activityLog/:activityLogId', 
	    name: 'ActivityLogDetail',
		layout: DefaultLayout,
	    component: ActivityLogDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/polls',
		name: 'Polls',
		layout: DefaultLayout,
		component: Polls,
	},
	{
	    path: '/poll/:pollId', 
	    name: 'PollDetail',
		layout: DefaultLayout,
	    component: PollDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/options',
		name: 'Options',
		layout: DefaultLayout,
		component: Options,
	},
	{
	    path: '/option/:optionId', 
	    name: 'OptionDetail',
		layout: DefaultLayout,
	    component: OptionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reports',
		name: 'Reports',
		layout: DefaultLayout,
		component: Reports,
	},
	{
	    path: '/report/:reportId', 
	    name: 'ReportDetail',
		layout: DefaultLayout,
	    component: ReportDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/badges',
		name: 'Badges',
		layout: DefaultLayout,
		component: Badges,
	},
	{
	    path: '/badge/:badgeId', 
	    name: 'BadgeDetail',
		layout: DefaultLayout,
	    component: BadgeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/subscriptions',
		name: 'Subscriptions',
		layout: DefaultLayout,
		component: Subscriptions,
	},
	{
	    path: '/subscription/:subscriptionId', 
	    name: 'SubscriptionDetail',
		layout: DefaultLayout,
	    component: SubscriptionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/advertisements',
		name: 'Advertisements',
		layout: DefaultLayout,
		component: Advertisements,
	},
	{
	    path: '/advertisement/:advertisementId', 
	    name: 'AdvertisementDetail',
		layout: DefaultLayout,
	    component: AdvertisementDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
